package br.local.brisatv;

import android.app.Activity;
import android.content.*;
import android.content.pm.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.os.Bundle;
import android.provider.Settings;
import android.view.*;
import android.widget.*;
import java.util.*;

public class Home extends Activity {
    final Map<String,ResolveInfo> apps=new LinkedHashMap<>();
    final List<String> fav=new ArrayList<>();
    LinearLayout body;
    ScrollView scroll;
    SharedPreferences prefs;
    float unit;
    boolean editing,home,advanced;
    TextView mode,hint;
    boolean large;
    String last="";
    TextView sizeButton;
    void resizeText(){
        large=!large;
        prefs.edit().putBoolean("large",large).apply();
        selected="";
        draw();
    }
    String headerHint(String key){
        switch(key){
            case "inputs": return "Escolha a entrada HDMI do console ou da TV a cabo.";
            case "settings": return "Ajuste imagem, som e rede da TV.";
            case "store": return "Procure aplicativos na Play Store.";
            case "intro": return "Veja sugestões de apps e escolha o que buscar.";
            default: return "Alterne entre os modos Simples e Avançado.";
        }
    }
    static final String STORE="@store";

    static final List<String> standard=Arrays.asList("com.netflix.ninja","com.amazon.amazonvideo.livingroom","com.google.android.youtube.tv","com.esaba.downloader");
    static final String[] names={"Netflix","Prime Video","YouTube","Downloader"};
    void listing(String pkg){
        if(!standard.contains(pkg))return;
        open(new Intent(Intent.ACTION_VIEW,android.net.Uri.parse("https://play.google.com/store/apps/details?id="+pkg))
            .setPackage("com.android.vending"));
    }
    void switchMode(){
        advanced=!advanced;
        prefs.edit().putBoolean("advanced",advanced).apply();
        editing=false;
        selected="";
        draw();
    }
    void menu(String title,List<String> items,android.content.DialogInterface.OnClickListener select){
        new android.app.AlertDialog.Builder(this).setTitle(title)
            .setItems(items.toArray(new String[0]),select).show();
    }
    void settings(String action){
        try{startActivity(new Intent(action));}
        catch(ActivityNotFoundException|SecurityException e){
            message("Atalho indisponível. Procure nos ajustes da TV.");
            open(new Intent(Settings.ACTION_SETTINGS));
        }
    }
    static final String[] suggestions={"Netflix","Prime Video","Play to Peer","Haze Pro","Downloader by AFTVnews"};
    void welcome(){
        LinearLayout content=row(true);
        content.setPadding(px(28),px(16),px(28),px(18));
        TextView intro=label("Escolha um app para consultar na Play Store.\nA instalação é opcional e feita na loja.",18);
        intro.setSingleLine(false);
        content.addView(intro);
        android.app.AlertDialog dialog=new android.app.AlertDialog.Builder(this)
            .setTitle("Boas-vindas ao SemPilha OS").create();
        for(String name:suggestions){
            boolean direct=name.equals("Downloader by AFTVnews");
            TextView item=label((direct?"↓   Ver ficha   ·   ":"Buscar   ·   ")+name,19);
            if(direct)item.setTextColor(0xffffb469);
            action(item,v->{
                android.net.Uri uri=direct?android.net.Uri.parse("https://play.google.com/store/apps/details?id=com.esaba.downloader")
                    :android.net.Uri.parse("market://search").buildUpon()
                    .appendQueryParameter("q",name).build();
                try{
                    startActivity(new Intent(Intent.ACTION_VIEW,uri).setPackage("com.android.vending"));
                }catch(ActivityNotFoundException|SecurityException e){
                    message("Busca indisponível. Procure por "+name+" na loja da TV.");
                }
            });
            welcomeRow(content,item);
        }
        TextView note=label("Play to Peer e Haze Pro são buscas sem ficha confirmada.\nA grafia de Haze Pro é incerta. Confira o desenvolvedor.",17);
        note.setSingleLine(false);
        note.setPadding(0,px(12),0,0);
        content.addView(note);
        TextView skip=label("Pular e ir ao início",19);
        action(skip,v->dialog.dismiss());
        welcomeRow(content,skip);
        ScrollView page=new ScrollView(this);
        page.addView(content);
        dialog.setView(page);
        dialog.show();
        content.getChildAt(1).requestFocus();
        prefs.edit().putBoolean("welcomeSeen",true).apply();
    }
    void welcomeRow(LinearLayout content,TextView item){
        item.setPadding(px(16),px(9),px(16),px(9));
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);
        lp.topMargin=px(10);
        content.addView(item,lp);
    }
    void quick(){
        menu("Acesso rápido",Arrays.asList("Entradas HDMI","Rede","Som","Configurações","Voltar ao Simples","Boas-vindas",large?"Texto normal":"Texto grande"),(d,i)->{
            switch(i){
                case 0: inputs(); break;
                case 1: settings(Settings.ACTION_WIFI_SETTINGS); break;
                case 2: settings(Settings.ACTION_SOUND_SETTINGS); break;
                case 3: open(new Intent(Settings.ACTION_SETTINGS)); break;
                case 4: switchMode(); break;
                case 5: welcome(); break;
                default: resizeText();
            }
        });
    }
    void store(){
        PackageManager pm=getPackageManager();
        Intent i=pm.getLeanbackLaunchIntentForPackage("com.android.vending");
        open(i!=null?i:pm.getLaunchIntentForPackage("com.android.vending"));
    }
    String appName(String p){return apps.get(p).loadLabel(getPackageManager()).toString();}
    void saveFavorites(String p){
        selected=fav.contains(p)?"fav"+p:"grid"+p;
        prefs.edit().putString("favorites",android.text.TextUtils.join(",",fav)).apply();
        draw();
    }
    void options(String p){
        int from=fav.indexOf(p);
        List<String> choices=new ArrayList<>();
        if(from<0 && fav.size()<5)choices.add("Adicionar aos favoritos");
        if(from>=0 && fav.size()>1)choices.add("Mover");
        List<String> replacements=new ArrayList<>(from<0?fav:apps.keySet());
        if(from>=0)replacements.removeAll(fav);
        if(!replacements.isEmpty())choices.add("Trocar favorito");
        if(from>=0)choices.add("Remover dos favoritos");
        menu(appName(p),choices,(d,i)->{
            String op=choices.get(i);
            if(op.equals("Mover")){
                List<String> positions=new ArrayList<>();
                for(String f:fav)positions.add((positions.size()+1)+" · "+appName(f));
                menu("Mover para a posição",positions,(dialog,index)->{
                    fav.remove(from);
                    fav.add(index,p);
                    saveFavorites(p);
                });
            }else if(op.equals("Trocar favorito")){
                List<String> labels=new ArrayList<>();
                for(String f:replacements)labels.add(appName(f));
                menu(from<0?"Substituir qual favorito?":"Trocar por",labels,(dialog,index)->{
                    String next=from<0?p:replacements.get(index);
                    fav.set(from<0?index:from,next);
                    saveFavorites(next);
                });
            }else{
                if(from<0)fav.add(p);else fav.remove(from);
                saveFavorites(p);
            }
        });
    }
    View first,edit;
    String selected="";
    int px(int n){return Math.round(n*unit);}
    LinearLayout row(boolean vertical){
        LinearLayout l=new LinearLayout(this);
        l.setOrientation(vertical?1:0);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }
    TextView label(String s,int size){
        TextView t=new TextView(this);
        t.setText(s);
        t.setTextSize(0,px(size));
        t.setTextColor(0xfff6fbff);
        t.setSingleLine();
        t.setEllipsize(android.text.TextUtils.TruncateAt.END);
        return t;
    }
    void style(View v,boolean focus){
        GradientDrawable bg=new GradientDrawable();
        bg.setCornerRadius(px(14));
        bg.setColor(focus?0xff193c29:0xff22292b);
        if(focus)bg.setStroke(px(4),0xff92ff9c);
        v.setBackground(bg);
    }
    void action(View v, View.OnClickListener click){
        v.setFocusable(true);
        int motion=getResources().getIdentifier("feedback","animator",getPackageName());
        v.setStateListAnimator(android.animation.AnimatorInflater.loadStateListAnimator(this,motion));
        v.setOnClickListener(click);
        style(v,false);
        v.setOnFocusChangeListener((a,f)->{
            style(a,f);
            if(f && hint!=null && a.getContentDescription()!=null)
                hint.setText("OK   ·   "+a.getContentDescription());
        });
    }
    void inputs(){
        List<String> names=new ArrayList<>();
        List<String> ids=new ArrayList<>();
        try{
            android.media.tv.TvInputManager manager=(android.media.tv.TvInputManager)getSystemService(TV_INPUT_SERVICE);
            if(manager!=null)for(android.media.tv.TvInputInfo info:manager.getTvInputList()){
                if(info.getType()!=android.media.tv.TvInputInfo.TYPE_HDMI || !info.isPassthroughInput())continue;
                CharSequence label=info.loadLabel(this);
                String name=android.text.TextUtils.isEmpty(label)?"HDMI":label.toString();
                CharSequence custom=info.loadCustomLabel(this);
                if(!android.text.TextUtils.isEmpty(custom))name+=" · "+custom;
                names.add(name);
                ids.add(info.getId());
            }
        }catch(RuntimeException unavailable){
            // Alguns firmwares restringem a consulta das entradas.
        }
        if(ids.isEmpty()){sourceHelp();return;}
        names.add("Como trocar pelo controle");
        new android.app.AlertDialog.Builder(this).setTitle("Entradas HDMI")
            .setItems(names.toArray(new String[0]),(dialog,index)->{
                if(index==ids.size()){sourceHelp();return;}
                try{
                    startActivity(new Intent(Intent.ACTION_VIEW,
                        android.media.tv.TvContract.buildChannelUriForPassthroughInput(ids.get(index))));
                    Toast.makeText(this,"Se a fonte não mudar, pressione Source ou Input no controle da TV.",Toast.LENGTH_LONG).show();
                }catch(ActivityNotFoundException|SecurityException unavailable){sourceHelp();}
            }).show();
    }
    void sourceHelp(){
        new android.app.AlertDialog.Builder(this).setTitle("Entradas HDMI")
            .setMessage("Para trocar a fonte manualmente, pressione Source ou Input no controle da TV. Escolha a entrada HDMI com as setas e confirme com OK.")
            .setPositiveButton("Voltar",null).show();
    }
    void shortcut(LinearLayout bar,String symbol,String title,View.OnClickListener click){
        TextView v=label(title,17);
        v.setContentDescription(headerHint(symbol));
        Drawable glyph=getDrawable(getResources().getIdentifier(symbol,"drawable",getPackageName()));
        glyph.setBounds(0,0,px(22),px(22));
        v.setCompoundDrawables(glyph,null,null,null);
        v.setCompoundDrawablePadding(px(6));
        action(v,click);
        v.setPadding(px(10),px(12),px(10),px(12));
        bar.addView(v);
        bar.addView(new Space(this),px(9),1);
    }
    public void onCreate(Bundle state){
        super.onCreate(state);
        home=getIntent().hasCategory(Intent.CATEGORY_HOME);
        prefs=getSharedPreferences("brisa",0);
        advanced=prefs.getBoolean("advanced",false);
        large=prefs.getBoolean("large",false);
        unit=getResources().getDisplayMetrics().widthPixels/1280f;
        LinearLayout root=row(true);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xff192d24,0xff101416,0xff101416}));
        root.setPadding(px(60),px(32),px(60),px(24));
        LinearLayout bar=row(false);
        ImageView mark=new ImageView(this);
        mark.setImageDrawable(getApplicationInfo().loadIcon(getPackageManager()));
        bar.addView(mark,px(56),px(56));
        TextView name=label(" SemPilha OS",24);
        name.setTypeface(Typeface.DEFAULT_BOLD);
        bar.addView(name);
        View divider=new View(this);
        divider.setBackgroundColor(0xff47604e);
        LinearLayout.LayoutParams rule=new LinearLayout.LayoutParams(Math.max(1,px(1)),px(30));
        rule.leftMargin=rule.rightMargin=px(17);
        bar.addView(divider,rule);
        TextClock clock=new TextClock(this);
        clock.setFormat12Hour("HH:mm");
        clock.setFormat24Hour("HH:mm");
        clock.setTextSize(0,px(39));
        clock.setTextColor(0xffddffe2);
        clock.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
        bar.addView(clock);
        bar.addView(new Space(this),new LinearLayout.LayoutParams(0,1,1));

        shortcut(bar,"inputs","Entradas",v->inputs());
        shortcut(bar,"store","Play Store",v->store());
        shortcut(bar,"settings","Configurações",v->open(new Intent(Settings.ACTION_SETTINGS)));
        shortcut(bar,"mode","Ativar Avançado",v->switchMode());
        mode=(TextView)bar.getChildAt(bar.getChildCount()-2);
        shortcut(bar,"intro","Boas-vindas",v->welcome());
        sizeButton=label("Aa",20);
        sizeButton.setPadding(px(9),px(9),px(9),px(9));
        action(sizeButton,v->resizeText());
        bar.addView(sizeButton);
        root.addView(bar);
        scroll=new ScrollView(this);
        body=row(true);
        scroll.addView(body);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        hint=label("Setas   Navegar          OK   Selecionar          Voltar   Retornar",17);
        hint.setTextColor(0xffb2c4bc);
        root.addView(hint);
        setContentView(root);
    }
    void message(String s){Toast.makeText(this,s,Toast.LENGTH_SHORT).show();}
    boolean open(Intent i){
        if(i!=null)try{startActivity(i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));return true;}
        catch(ActivityNotFoundException|SecurityException ignored){}
        message("Indisponível nesta TV");
        return false;
    }
    protected void onNewIntent(Intent i){
        super.onNewIntent(i);
        home=i.hasCategory(Intent.CATEGORY_HOME);
        selected="";
        editing=false;
    }
    protected void onResume(){
        super.onResume();
        PackageManager pm=getPackageManager();
        List<ResolveInfo> list=pm.queryIntentActivities(new Intent(Intent.ACTION_MAIN)
            .addCategory(Intent.CATEGORY_LEANBACK_LAUNCHER),0);
        Collections.sort(list,new ResolveInfo.DisplayNameComparator(pm));
        apps.clear();
        for(ResolveInfo r:list){
            String p=r.activityInfo.packageName;
            if(r.activityInfo.exported&&!p.equals(getPackageName()))apps.put(p,r);
        }
        last=prefs.getString("last","");
        if(!apps.containsKey(last)){last="";prefs.edit().remove("last").apply();}
        fav.clear();
        String defaults=android.text.TextUtils.join(",",standard);
        for(String p:prefs.getString("favorites",defaults).split(","))
            if(apps.containsKey(p))fav.add(p);
        draw();
        if(!prefs.getBoolean("welcomeSeen",false))welcome();
    }
    void heading(String title){
        TextView t=label(title,large?31:25);
        t.setPadding(0,px(26),0,px(14));
        body.addView(t);
    }
    void toggle(String p){
        if(!fav.remove(p)){
            if(fav.size()==5){message("Remova um favorito primeiro");return;}
            fav.add(p);
        }
        prefs.edit().putString("favorites",android.text.TextUtils.join(",",fav)).apply();
        draw();
    }
    View tile(String p,boolean top){
        LinearLayout card=row(true);
        card.setGravity(Gravity.CENTER);
        if(STORE.equals(p)){
            card.addView(label("▷  Play Store",19));
            card.setContentDescription(headerHint("store"));
            action(card,v->store());
            card.setTag("grid"+STORE);
            return card;
        }
        if(standard.contains(p)&&!apps.containsKey(p)){
            String name=names[standard.indexOf(p)];
            card.addView(label(name,large?23:20));
            TextView link=label("Ver na loja",large?19:16);
            link.setTextColor(0xff92ff9c);
            card.addView(link);
            card.setContentDescription("Ver "+name+" na Play Store e conferir disponibilidade");
            action(card,v->listing(p));
            card.setTag("fav"+p);
            if(first==null)first=card;
            if(advanced&&top)card.setOnKeyListener((v,key,event)->{
                if(key!=KeyEvent.KEYCODE_DPAD_UP)return false;
                if(event.getAction()==KeyEvent.ACTION_DOWN && event.getRepeatCount()==0)quick();
                return true;
            });
            return card;
        }
        boolean button=p==null;
        String title=button?(editing?"Concluir":"+  Editar"):apps.get(p).loadLabel(getPackageManager()).toString();
        if(!button){
            ImageView icon=new ImageView(this);
            icon.setImageDrawable(apps.get(p).loadIcon(getPackageManager()));
            boolean recent=top&&!editing&&p.equals(last);
            if(recent)card.addView(label("Último app",large?19:16));
            int side=px(recent?60:top?84:60);
            card.addView(icon,side,side);
            if(editing&&fav.contains(p))title="★ "+title;
        }else edit=card;
        TextView text=label(title,large?25:top?21:18);
        text.setPadding(px(8),px(6),px(8),0);
        card.addView(text);
        String info=button?(editing?"Concluir edição":"Escolha até cinco favoritos"):editing?
            (fav.contains(p)?"Remover dos favoritos · ":"Adicionar aos favoritos · ")+appName(p):
            (p.equals(last)?"Reabrir ":"Abrir ")+appName(p)+(advanced?"    ·    Segure OK para organizar":"");
        card.setContentDescription(info);
        action(card,v->{
            if(button){editing=!editing;selected="";draw();return;}
            selected=(editing?"grid":top?"fav":"grid")+p;
            if(editing){toggle(p);return;}
            ActivityInfo a=apps.get(p).activityInfo;
            if(open(new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LEANBACK_LAUNCHER)
                .setClassName(p,a.name).addFlags(Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED))){
                prefs.edit().putString("last",p).apply();
            }
        });
        if(advanced && !editing){
            if(!button)card.setOnLongClickListener(v->{options(p);return true;});
            if(top)card.setOnKeyListener((v,key,event)->{
                if(key!=KeyEvent.KEYCODE_DPAD_UP)return false;
                if(event.getAction()==KeyEvent.ACTION_DOWN && event.getRepeatCount()==0)quick();
                return true;
            });
        }
        card.setTag((top?"fav":"grid")+p);
        if(first==null)first=card;
        return card;
    }
    void grid(List<String> items,boolean top){
        int columns=top?Math.max(6,items.size()):large?5:6;
        for(int i=0;i<items.size();i+=columns){
            LinearLayout line=row(false);
            for(int j=0;j<columns;j++){
                LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,px(top?158:122),1);
                if(j>0)lp.leftMargin=px(16);
                line.addView(i+j<items.size()?tile(items.get(i+j),top):new Space(this),lp);
            }
            if(top&&advanced){
                GradientDrawable glass=new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                    new int[]{0xff47604e,0xff242d2a,0xff32483c});
                glass.setCornerRadius(px(22));
                glass.setStroke(Math.max(1,px(1)),0x7791ed9a);
                line.setBackground(glass);
                line.setPadding(px(10),px(10),px(10),px(10));
            }else line.setPadding(0,0,0,px(14));
            body.addView(line);
        }
    }
    void draw(){
        sizeButton.setContentDescription(large?"Restaurar texto normal":"Aumentar texto e usar cinco colunas");
        sizeButton.setTextColor(large?0xff92ff9c:Color.WHITE);
        hint.setTextSize(0,px(large?23:18));
        mode.setText(advanced?"Voltar ao Simples":"Ativar Avançado");
        hint.setText(advanced&&!editing?"↑   Acesso rápido          ↓   Aplicativos e Play Store          Segure OK   Organizar          Voltar   Início":"Setas   Navegar          OK   Selecionar          Voltar   Retornar");
        body.removeAllViews();
        first=null;
        heading("Favoritos");
        List<String> top=new ArrayList<>(fav);
        boolean initial=!prefs.contains("favorites")&&!editing;
        if(initial)top=new ArrayList<>(standard);
        top.add(null);
        if(!editing&&!last.isEmpty()&&!fav.contains(last))top.add(last);
        grid(top,true);
        heading(editing?"OK para adicionar ou remover   ·   "+fav.size()+" de 5":"Todos os aplicativos");
        List<String> all=new ArrayList<>(apps.keySet());
        if(advanced&&!editing)all.add(0,all.remove("com.android.vending")?"com.android.vending":STORE);
        grid(all,false);
        if(!initial&&!editing){
            List<String> absent=new ArrayList<>(standard);
            absent.removeAll(apps.keySet());
            if(!absent.isEmpty()){
                heading("Na Play Store");
                grid(absent,false);
            }
        }
        if(apps.isEmpty())heading("Nenhum aplicativo de TV encontrado");
        View target=body.findViewWithTag(selected);
        if(target==null)target=editing&&!apps.isEmpty()?body.findViewWithTag("grid"+apps.keySet().iterator().next()):first;
        target.requestFocus();
        if(selected.isEmpty())scroll.scrollTo(0,0);
    }
    public void onBackPressed(){
        if(editing||!first.isFocused()){
            editing=false;selected="";draw();
        }else if(!home)finish();
    }
}
