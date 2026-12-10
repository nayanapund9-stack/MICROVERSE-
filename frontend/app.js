const $=id=>document.getElementById(id);
const fields=[["temperature","tempOut",v=>v+" °C"],["ph","phOut",v=>Number(v).toFixed(1)],["light","lightOut",v=>v+"%"],["salinity","saltOut",v=>Number(v).toFixed(1)+" PSU"]];
fields.forEach(([id,out,format])=>$(id).addEventListener("input",e=>$(out).textContent=format(e.target.value)));
$("themeToggle").addEventListener("click",()=>document.body.classList.toggle("dark"));
$("runSimulation").addEventListener("click",async()=>{
 const inputs={temperature:Number($("temperature").value),ph:Number($("ph").value),light:Number($("light").value),salinity:Number($("salinity").value)};
 const button=$("runSimulation");button.disabled=true;button.textContent="Running scenario…";
 try{
  const response=await fetch("http://127.0.0.1:8000/simulations/run",{method:"POST",headers:{"Content-Type":"application/json"},body:JSON.stringify(inputs)});
  if(!response.ok)throw new Error("API unavailable");const data=await response.json();showResult(data.exploratory_index,"Backend scenario completed");
 }catch(error){
  const tempFit=1-Math.abs(inputs.temperature-25)/50,phFit=1-Math.abs(inputs.ph-7)/6,lightFit=inputs.light/100,saltFit=1-Math.min(inputs.salinity,10)/15;
  const index=Math.max(0,Math.min(100,Math.round((tempFit*.25+phFit*.25+lightFit*.25+saltFit*.25)*100)));
  showResult(index,"Local demonstration calculation");
 }
 button.disabled=false;button.innerHTML='Run exploratory scenario <span>→</span>';
});
function showResult(score,state){$("score").textContent=score;$("meterFill").style.width=score+"%";$("resultState").textContent=state;$("resultText").textContent="The scenario has been processed. This index is a software demonstration and does not represent measured cyanobacterial growth or survival."}