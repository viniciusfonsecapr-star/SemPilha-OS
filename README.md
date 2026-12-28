# SemPilha OS 0.9

## Aplicativos na primeira abertura

Netflix, Prime Video, YouTube e Downloader têm atalhos iniciais. O launcher abre o app de TV instalado quando reconhece o pacote. Caso contrário, o atalho mostra **Ver na loja** e solicita a ficha na Google Play. A instalação depende de confirmação, disponibilidade na região e compatibilidade da TV. As quatro aplicações são separadas do APK do launcher.

Ao personalizar favoritos, as escolhas salvas têm prioridade. As sugestões ausentes ficam abaixo da grade em **Na Play Store**. O launcher não solicita permissão para instalar pacotes. A prévia simula os três serviços de vídeo instalados e o Downloader ausente.


- O rodapé descreve a ação do item em foco.
- Use **Aa** na barra superior ou o painel do modo Avançado para alternar entre texto normal e grande. A grade passa de seis para cinco colunas. O tamanho dos títulos, dos nomes dos aplicativos e da dica fica salvo.
- **Último app** mostra o aplicativo mais recente aberto pela grade ou pelos favoritos. Se já for favorito, o cartão recebe a indicação sem mudar de posição. Caso contrário, o atalho aparece após Editar, sem consumir uma vaga. O launcher guarda somente o identificador mais recente no aparelho e limpa a referência se o app deixar de aparecer. O atalho abre o aplicativo, sem garantia de retomar o conteúdo.

Launcher para Android TV e Google TV com navegação pelo controle, favoritos e atalhos para entradas da TV. Sem anúncios, acesso próprio à internet ou instalação automática. Mantém o Android e o launcher de fábrica.

[Símbolo vetorial](docs/simbolo.svg) · [Marca horizontal transparente](docs/marca.png)

![Modo Simples com foco verde](docs/inicio.jpg)

[Ver modo Avançado](docs/avancado.jpg) · [Prévia local](Previa.html)

Para experimentar no computador, baixe o projeto completo e abra Previa.html no navegador. Use setas, Enter e Esc. As imagens mostram a simulação, com aplicativos ilustrativos.

O nome mudou na versão 0.5. Mantivemos o identificador interno e as preferências para permitir atualizações com o mesmo certificado. Uma compilação em outro computador gera uma assinatura de teste diferente.

## Boas-vindas opcionais

Se ainda não viu as boas-vindas,
use Pular ou Voltar para ir ao início. A tela não reaparece automaticamente
enquanto os dados locais forem mantidos. Reabra por Boas-vindas na barra
superior ou no Acesso rápido do Avançado. O modo e os favoritos são
independentes dessa escolha.

Escolha um item por vez com OK. Netflix e Prime Video usam buscas por nome
para permitir variantes compatíveis com a TV. Play to Peer e Haze Pro
também são pesquisas literais, sem identificação oficial confirmada.
A grafia de Haze Pro foi inferida. Confira o desenvolvedor e a compatibilidade.
O atalho laranja abre a [ficha do Downloader by AFTVnews](https://play.google.com/store/apps/details?id=com.esaba.downloader).
Nenhum item inicia instalação ou download. A loja pode exigir conta e
conexão e pode não oferecer a ficha ou a busca em determinada TV.
Volte da loja para escolher outro item.

Na prévia offline, Enter simula cada ação. O teste verifica os cinco itens,
o endereço do Downloader, Pular, recarga e reabertura nos dois modos.
A captura fica em build/boas-vindas.jpg.

## Modos e controle

O Simples é o padrão, inclusive na atualização da 0.2. Suba até a barra
superior e escolha **Ativar Avançado**. A escolha fica salva separadamente
da lista de favoritos. No Avançado, suba a partir dos favoritos e escolha
**Voltar ao Simples** no painel. Também há um botão no cabeçalho.

| Ação | Simples | Avançado |
| --- | --- | --- |
| OK curto em um app | Abrir | Abrir |
| Organizar | + Editar | + Editar ou segurar OK sobre um app |
| Cima nos favoritos | Barra superior | Painel com HDMI, Rede, Som, Configurações e troca de modo |
| Baixo nos favoritos | Grade de apps | Grade com Play Store na primeira posição |
| Barra de favoritos | Fundo liso | Degradê e borda estáticos, sem desfoque contínuo |

No Avançado, fora da edição, segure OK (Enter por 550 ms na prévia).
Escolha Mover e a posição de destino, Trocar favorito e o substituto,
ou Remover dos favoritos. Na grade também é possível adicionar ou trocar.
As opções dependem das vagas e dos apps disponíveis. Nenhuma desinstala.
Voltar ou Esc cancela o diálogo atual. Os dois modos compartilham a
mesma ordem em cada ambiente. A prévia e o Android têm dados independentes.

Rede tenta abrir os ajustes Wi-Fi. Som tenta abrir os ajustes de áudio.
Se o atalho falhar, o app tenta os ajustes gerais e avisa se indisponíveis.
O launcher não lê o estado da rede nem altera volume, conexões ou sinal.
A Play Store depende dos serviços instalados. Não há API privada de marca.


Launcher nativo em Java para Android TV a partir do Android 6 (API 23).
O pacote br.local.brisatv não pede permissões, não acessa a rede e não
altera configurações. Aplicativos externos continuam com seus próprios
requisitos de rede, conta e assinatura.

## Experimente no PC

Abra Previa.html com dois cliques, mantendo res ao lado. Use as setas,
Enter e Esc. Os apps e ícones são ilustrativos. Abrir mostra uma mensagem.
A seleção é salva no navegador quando o armazenamento local está disponível.
Para repetir o teste automatizado com Node, Playwright e Edge já instalados,
execute `node teste.cjs` nesta pasta. A captura fica em build/preview.jpg.

## Controle remoto

- Setas navegam. OK abre o item. Suba para acessar Entradas, Play Store e Configurações.
- Em + Editar, use OK nos aplicativos para incluir ou retirar. A estrela
  identifica os escolhidos. Até cinco, em ordem de inclusão. Remover e
  incluir de novo leva o app ao fim. Concluir ou Voltar termina a edição.
- Voltar retorna ao início e, se aberto como app, outro Voltar sai.
- Na primeira configuração, Netflix, Prime Video, YouTube e Downloader entram se
  detectados pelos identificadores de TV conhecidos. Variantes podem ser
  adicionadas manualmente. As preferências ficam no próprio aparelho.
- A grade usa nomes e ícones instalados e uma entrada por pacote com
  atividade de TV LEANBACK_LAUNCHER. Atualiza ao retornar ao launcher.
  Apps exclusivos de celular ou ocultos pelo sistema podem ficar de fora.

## Entradas e ajustes da TV

Na fileira superior, abra Entradas com OK. Use as setas para escolher
uma porta HDMI e confirme com OK. Voltar fecha a lista. No PC, use
seta para cima a partir do primeiro favorito, Enter e Esc. As três portas
da prévia são fictícias. A captura do seletor fica em build/entradas.jpg.

No Android, TvInputManager consulta as fontes HDMI expostas pelo sistema.
O app solicita a abertura por ACTION_VIEW com a URI de passagem do
TvContract. O fabricante pode omitir entradas, bloquear ou ignorar o
pedido. A abertura de uma atividade não confirma a troca de sinal.
Se necessário, pressione Source ou Input no controle físico da TV,
selecione HDMI e confirme com OK. A ajuda aparece caso a consulta não
retorne portas ou não exista um aplicativo autorizado para abrir a fonte.

Configurações abre os ajustes do sistema. Imagem, som e rede dependem
dos menus disponíveis no aparelho. Nenhum privilégio adicional é usado.

## Compatibilidade

SemPilhaOS-debug.apk é uma versão de desenvolvimento com chave local de teste.
O manifesto oferece abertura como aplicativo e como HOME. Só o sistema
decide se permite escolher outra tela inicial. Se não oferecer essa opção,
use como app. Mantenha o launcher original habilitado. Não há suporte
a Roku TV ou sistemas sem Android. A loja precisa estar presente e habilitada.

A assinatura e o manifesto foram conferidos no computador. A prévia HTML
é independente do APK. Não houve execução em Android ou emulador.
Ainda falta validar foco, retorno dos apps, desempenho e seleção de HOME
no modelo real com autorização do proprietário.

## Testes comparativos

O teste em Edge usa um perfil temporário. Verifica início no Simples,
edição, recarga, abertura simulada de apps e HDMI, passagem ao Avançado,
persistência, painel, Play Store, toque curto, pressão longa, mover,
trocar, remover, adicionar e retorno ao Simples com a ordem preservada.
As capturas ficam em build/preview.jpg, entradas.jpg, avancado.jpg e painel.jpg.
Em uma cópia nova, instale Playwright localmente com
`npm install --no-save --package-lock=false playwright` se necessário.

Para comparar em aparelhos autorizados, anote marca, modelo, versão do
Android TV ou Google TV e controle. Repita o mesmo roteiro nos dois modos
após reiniciar, incluindo lista vazia e cinco favoritos. Compare tempo
até o primeiro foco, resposta a dez toques direcionais e consumo de memória.
Confira se segurar OK abre apenas o menu, se Voltar restaura o foco e se
os atalhos abrem as telas corretas. Registre falhas e opções ausentes.
Não há medições de desempenho nem garantia de suporte por marca.

## Compilação no PowerShell 7

Build portátil para Windows. Com Android SDK local contendo platforms/android-34
e build-tools/34.0.0, use `./build.ps1 -Sdk "D:\Android\Sdk"` ou ANDROID_HOME.
Assim o build pode rodar offline. O parâmetro -Tools permite indicar apenas
a pasta de ferramentas. Sem a plataforma, o script usa o cache ou baixa
o ZIP oficial e compara seu SHA-256 com o arquivo testado antes de extrair.


Execute `./build.ps1` com JDK 25 no PATH, tar, curl e Android Build Tools
34 em ~/android-tools/build-tools/android-14 ou passe -Tools com o caminho
absoluto das ferramentas. O script usa aapt2, javac, D8, zipalign e apksigner e verifica o APK.
A pasta build contém o cache e a chave descartável debug.jks. Preserve
essa chave para atualizar o mesmo APK de teste. Não use em produção.
O processo não usa adb nem instala o app.

## Antes de compartilhar

Mantenha apenas os fontes, recursos próprios em res, manifesto, scripts,
prévia, README e .gitignore. Revise o conteúdo preparado para commit.
O .gitignore exclui arquivos locais, chaves e artefatos, mas não remove
arquivos já rastreados nem oculta caminhos escritos dentro dos fontes.
O build novo gera uma senha local em build/local-signing.txt. Mantenha a pasta build privada. A chave é apenas para testes.
Nenhuma licença foi definida.
