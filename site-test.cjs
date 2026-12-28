const {chromium}=require('playwright')
const assert=require('node:assert/strict')
const {pathToFileURL}=require('node:url')
require('node:fs').mkdirSync(__dirname+'/build',{recursive:true})
;(async()=>{
 const b=await chromium.launch({channel:'msedge'})
 try{
  const p=await b.newPage()
  const errors=[]
  p.on('pageerror',e=>errors.push(e.message))
  p.on('requestfailed',r=>errors.push(r.url()))
  await p.goto(process.argv[2]||pathToFileURL(__dirname+'/index.html').href)
  for(const width of [360,390,768,1024,1440]){
   await p.setViewportSize({width,height:940})
   assert.ok(await p.evaluate(()=>document.documentElement.scrollWidth<=innerWidth))
   for(const k of ['a','g','e','s']){
    await p.locator('label[for='+k+']').click()
    await p.locator('figure.'+k+' img').evaluate(i=>i.decode())
    assert.equal(await p.locator('figure:visible').count(),1)
   }
   await p.evaluate(()=>scrollTo(0,0))
   if(width===390)await p.screenshot({path:'build/mobile.png'})
  }
  if(!process.argv[2]){
   const bannerStyle=await p.addStyleTag({content:'.actions,small{display:none}.hero{height:50vw}.stamp{font-size:1.5vw}.copy p{font-size:1.8vw}.copy:before{content:"100 PLOS";display:block;color:#92ff9c;font-weight:800;letter-spacing:.18em;font-size:1.5vw;margin-bottom:3vw}'})
   await p.locator('.hero').screenshot({path:'docs/banner.png'})
   await bannerStyle.evaluate(e=>e.remove())
  }
  await p.locator('.secondary').click()
  await p.locator('#welcome').waitFor()
  await p.keyboard.press('Escape')
  await p.keyboard.press('ArrowRight')
  assert.equal(await p.evaluate(()=>document.activeElement.id),'fav5')
  assert.deepEqual(errors,[])
  console.log('OK — galeria, imagens, navegação e prévia')
 }finally{await b.close()}
})().catch(e=>{console.error(e);process.exitCode=1})
