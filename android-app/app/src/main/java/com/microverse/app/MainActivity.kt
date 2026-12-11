package com.microverse.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Forest = Color(0xFF315B45)
private val Sage = Color(0xFFE5EBDD)
private val Cream = Color(0xFFF7F6EF)
private val Ink = Color(0xFF26372D)
private val Muted = Color(0xFF718075)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.AppTheme)
        super.onCreate(savedInstanceState)
        setContent { MicroverseApp() }
    }
}

private data class Microbe(val name: String, val group: String, val type: String, val summary: String)
private val groups = listOf("All", "Bacteria", "Archaea", "Fungi", "Microalgae", "Protozoa", "Viruses")
private val microbes = listOf(
    Microbe("Anabaena sp.", "Bacteria", "Cyanobacteria", "Photosynthetic bacteria studied for nitrogen fixation and aquatic ecology."),
    Microbe("Escherichia coli", "Bacteria", "Bacterium", "A well-studied bacterial model used across molecular biology."),
    Microbe("Bacillus subtilis", "Bacteria", "Bacterium", "A model organism for bacterial cell biology and sporulation research."),
    Microbe("Deinococcus radiodurans", "Bacteria", "Bacterium", "A model for studying resistance to several environmental stressors."),
    Microbe("Pseudomonas putida", "Bacteria", "Bacterium", "A soil-associated model in environmental and metabolic research."),
    Microbe("Halobacterium salinarum", "Archaea", "Halophilic archaeon", "An archaeal model associated with high-salinity environments."),
    Microbe("Methanocaldococcus jannaschii", "Archaea", "Methanogen", "A hyperthermophilic methanogen from deep-sea environments."),
    Microbe("Saccharomyces cerevisiae", "Fungi", "Yeast", "A model eukaryote used in genetics and cell biology."),
    Microbe("Aspergillus niger", "Fungi", "Filamentous fungus", "A widely studied fungus used in biotechnology."),
    Microbe("Chlorella vulgaris", "Microalgae", "Green microalga", "A unicellular alga studied in photosynthesis and aquatic systems."),
    Microbe("Dunaliella salina", "Microalgae", "Green microalga", "A salt-tolerant microalga studied in carotenoid biology."),
    Microbe("Paramecium caudatum", "Protozoa", "Ciliate", "A freshwater ciliate used to study single-celled eukaryotes."),
    Microbe("Amoeba proteus", "Protozoa", "Amoeba", "A free-living amoeba used in cell biology education."),
    Microbe("Bacteriophage T4", "Viruses", "Bacteriophage", "A virus that infects bacteria and is a classic molecular biology model."),
    Microbe("Influenza A virus", "Viruses", "RNA virus", "An enveloped RNA virus studied in virology and public health."),
    Microbe("Lactiplantibacillus plantarum", "Bacteria", "Lactic acid bacterium", "A lactic acid bacterium studied in plant fermentations, food microbiology and host-associated environments."),
    Microbe("Bacillus megaterium", "Bacteria", "Bacterium", "A large, spore-forming soil bacterium used in biotechnology and cell biology."),
    Microbe("Methanobrevibacter smithii", "Archaea", "Methanogenic archaeon", "A common human-gut methanogen studied in microbial ecology."),
    Microbe("Thermococcus kodakarensis", "Archaea", "Hyperthermophilic archaeon", "A heat-loving archaeal model used in studies of archaeal genetics and enzymes."),
    Microbe("Penicillium chrysogenum", "Fungi", "Filamentous fungus", "A filamentous fungus historically important in penicillin production."),
    Microbe("Nannochloropsis oceanica", "Microalgae", "Eustigmatophyte microalga", "A marine microalga studied for photosynthesis, lipid metabolism and biotechnology."),
    Microbe("Euglena gracilis", "Microalgae", "Flagellated microalga", "A mixotrophic unicellular eukaryote studied in photosynthesis and cell physiology."),
    Microbe("Tetrahymena thermophila", "Protozoa", "Ciliate", "A ciliate model used in research on cell biology, gene expression and telomeres."),
    Microbe("Bacteriophage lambda", "Viruses", "Bacteriophage", "A bacterial virus widely used to study gene regulation and lysogeny.")
)
private data class Resource(val name: String, val detail: String, val url: String)
private val resources = listOf(
    Resource("PubMed", "Biomedical and life-science literature", "https://pubmed.ncbi.nlm.nih.gov/"),
    Resource("Europe PMC", "Life-science publications", "https://europepmc.org/"),
    Resource("NCBI Datasets", "Genome and organism datasets", "https://www.ncbi.nlm.nih.gov/datasets/"),
    Resource("NCBI GEO", "Functional genomics experiments", "https://www.ncbi.nlm.nih.gov/geo/"),
    Resource("NASA OSDR", "Space biology data and omics studies", "https://osdr.nasa.gov/"),
    Resource("NASA Technical Reports", "NASA research and technical documents", "https://ntrs.nasa.gov/"),
    Resource("MGnify", "Microbiome analysis and sequence data", "https://www.ebi.ac.uk/metagenomics/"),
    Resource("Protein Data Bank", "3D structures of biological macromolecules", "https://www.rcsb.org/")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MicroverseApp() {
    var dark by remember { mutableStateOf(false) }
    var tab by remember { mutableStateOf("Home") }
    var query by remember { mutableStateOf("") }
    var group by remember { mutableStateOf("All") }
    var selected by remember { mutableStateOf<Microbe?>(null) }
    var selectedOrganism by remember { mutableStateOf(microbes.first()) }
    var temp by remember { mutableFloatStateOf(25f) }
    var ph by remember { mutableFloatStateOf(7f) }
    var labMode by remember { mutableStateOf("Growth") }
    var environment by remember { mutableStateOf("ISS") }
    var note by remember { mutableStateOf("") }
    val scheme = if (dark) darkColorScheme(primary = Color(0xFF9BC9A4), background = Color(0xFF101D17), surface = Color(0xFF192920), onBackground = Color(0xFFE7EFE8), onSurface = Color(0xFFE7EFE8)) else lightColorScheme(primary = Forest, background = Cream, surface = Color.White, onBackground = Ink, onSurface = Ink)
    val visible = microbes.filter { (group == "All" || it.group == group) && (it.name.contains(query, true) || it.group.contains(query, true) || it.type.contains(query, true)) }
    MaterialTheme(colorScheme = scheme) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            topBar = {
                Row(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface).statusBarsPadding().padding(horizontal = 20.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        MicroverseLogo(Modifier.size(38.dp))
                        Column(Modifier.padding(start = 10.dp)) {
                            Text("MICROVERSE", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, letterSpacing = 2.sp, fontSize = 16.sp)
                            Text("Explore. Stimulate. Discover.", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .65f), fontSize = 9.sp, letterSpacing = .35.sp)
                        }
                    }
                    IconButton(onClick = { dark = !dark }) { Icon(if (dark) Icons.Default.LightMode else Icons.Default.DarkMode, "Toggle theme") }
                }
            },
            bottomBar = {
                NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                    listOf("Home", "Explorer", "Compare", "Labs", "Research").forEach { item ->
                        NavigationBarItem(selected = tab == item, onClick = { tab = item; selected = null }, icon = {
                            Icon(when(item) { "Home" -> Icons.Default.Home; "Explorer" -> Icons.Default.Science; "Compare" -> Icons.Default.CompareArrows; "Labs" -> Icons.Default.BubbleChart; else -> Icons.Default.MenuBook }, item)
                        }, label = { Text(item) })
                    }
                }
            }
        ) { pad ->
            when (tab) {
                "Home" -> HomeScreen(Modifier.padding(pad), { tab = "Explorer" }, { tab = "Labs" })
                "Explorer" -> if (selected == null) ExplorerScreen(Modifier.padding(pad), query, { query = it }, group, { group = it }, visible) { selectedOrganism = it; selected = it } else DetailScreen(Modifier.padding(pad), selected!!) { selected = null }
                "Compare" -> CompareScreen(Modifier.padding(pad), microbes)
                "Labs" -> LabsScreen(Modifier.padding(pad), labMode, { labMode = it }, environment, { environment = it }, temp, { temp = it }, ph, { ph = it }, selectedOrganism, { selectedOrganism = it })
                else -> ResearchScreen(Modifier.padding(pad), note, { note = it })
            }
        }
    }
}

@Composable
private fun MicroverseLogo(modifier: Modifier = Modifier) {
    Canvas(modifier.background(Color(0xFF123D2D), RoundedCornerShape(14.dp)).padding(4.dp)) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = size.minDimension * .30f
        drawCircle(Color(0xFF9FCB68), radius = r, center = androidx.compose.ui.geometry.Offset(cx, cy))
        drawCircle(Color(0xFF315B45), radius = r * .88f, center = androidx.compose.ui.geometry.Offset(cx, cy))
        // Tiny microbial forms inside the planet.
        listOf(
            androidx.compose.ui.geometry.Offset(cx-r*.45f, cy-r*.18f),
            androidx.compose.ui.geometry.Offset(cx+r*.28f, cy-r*.42f),
            androidx.compose.ui.geometry.Offset(cx+r*.38f, cy+r*.30f),
            androidx.compose.ui.geometry.Offset(cx-r*.20f, cy+r*.42f)
        ).forEachIndexed { index, point ->
            drawCircle(if (index % 2 == 0) Color(0xFFC7E58B) else Color(0xFF77B95D), radius = r*.12f, center = point)
        }
        // Golden orbital ring.
        rotate(-24f, pivot = androidx.compose.ui.geometry.Offset(cx, cy)) {
            drawOval(Color(0xFFD5D879), topLeft = androidx.compose.ui.geometry.Offset(cx-r*1.65f, cy-r*.43f), size = androidx.compose.ui.geometry.Size(r*3.3f, r*.86f), style = Stroke(width = size.minDimension*.055f))
        }
        // Botanical leaves at the base.
        drawOval(Color(0xFF9FCB68), topLeft = androidx.compose.ui.geometry.Offset(cx-r*1.55f, cy+r*.55f), size = androidx.compose.ui.geometry.Size(r*1.05f, r*.36f))
        drawOval(Color(0xFF6DAD55), topLeft = androidx.compose.ui.geometry.Offset(cx+r*.48f, cy+r*.55f), size = androidx.compose.ui.geometry.Size(r*1.05f, r*.36f))
    }
}

@Composable
private fun Heading(kicker: String, title: String) {
    Column(Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
        Text(kicker.uppercase(), color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
        Text(title, color = MaterialTheme.colorScheme.onBackground, fontSize = 27.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun HomeScreen(mod: Modifier, explore: () -> Unit, labs: () -> Unit) {
    LazyColumn(mod.fillMaxSize(), contentPadding = PaddingValues(bottom = 24.dp)) {
        item {
            Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp).background(Sage, RoundedCornerShape(24.dp)).padding(23.dp)) {
                Text("MICROVERSE", color = Forest, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Text("Explore. Stimulate. Discover.", color = Forest.copy(alpha = .8f), fontSize = 10.sp, fontWeight = FontWeight.SemiBold, letterSpacing = .5.sp)
                Spacer(Modifier.height(14.dp))
                Text("Explore living\nsystems.", color = Ink, fontSize = 34.sp, lineHeight = 39.sp, fontWeight = FontWeight.Bold)
                Text("A small world of complex possibilities. Explore organisms, configure environmental scenarios and connect with scientific repositories.", color = Muted, fontSize = 13.sp, lineHeight = 20.sp, modifier = Modifier.padding(top = 10.dp))
                Row(Modifier.padding(top = 18.dp), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                    Button(onClick = explore, colors = ButtonDefaults.buttonColors(containerColor = Forest), shape = RoundedCornerShape(11.dp)) { Text("Explore library") }
                    OutlinedButton(onClick = labs, shape = RoundedCornerShape(11.dp)) { Text("Open labs") }
                }
                Text("✿       ◌       ✳", color = Forest.copy(alpha = .65f), fontSize = 28.sp, modifier = Modifier.align(Alignment.End).padding(top = 14.dp))
            }
        }
        item { Heading("Your research space", "Microbial universe") }
        item {
            Row(Modifier.padding(horizontal = 15.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard("06", "Life groups", Modifier.weight(1f))
                StatCard(microbes.size.toString(), "Starter profiles", Modifier.weight(1f))
                StatCard("03", "Space settings", Modifier.weight(1f))
            }
        }
        item {
            Card(Modifier.fillMaxWidth().padding(15.dp).clickable { labs() }, colors = CardDefaults.cardColors(containerColor = Color(0xFFECE8F1)), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.padding(18.dp)) {
                    Text("SPACE MICROBIOLOGY", color = Forest, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.3.sp)
                    Text("Life beyond Earth", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Ink)
                    Text("Explore ISS, lunar and Mars scenarios, including microgravity and extreme environments.", color = Ink.copy(alpha = .75f), fontSize = 12.sp)
                    Text("Explore space lab  ↗", color = Forest, fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.padding(top = 12.dp))
                }
            }
        }
        item { Text("Scientific integrity: starter profiles are catalogue examples. Predictions require sourced parameters and experimental validation.", Modifier.padding(horizontal = 20.dp), color = Muted, fontSize = 10.sp) }
    }
}

@Composable
private fun StatCard(value: String, label: String, mod: Modifier) {
    Card(mod, shape = RoundedCornerShape(17.dp)) {
        Column(Modifier.padding(15.dp)) { Text(value, color = MaterialTheme.colorScheme.primary, fontSize = 22.sp, fontWeight = FontWeight.Bold); Text(label, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .65f), fontSize = 11.sp) }
    }
}

@Composable
private fun ExplorerScreen(mod: Modifier, query: String, setQuery: (String) -> Unit, group: String, setGroup: (String) -> Unit, visible: List<Microbe>, choose: (Microbe) -> Unit) {
    Column(mod.fillMaxSize()) {
        Heading("Catalogue", "Organism explorer")
        OutlinedTextField(query, setQuery, Modifier.fillMaxWidth().padding(horizontal = 15.dp), placeholder = { Text("Search organism or group") }, leadingIcon = { Icon(Icons.Default.Search, null) }, singleLine = true, shape = RoundedCornerShape(15.dp))
        LazyRow(contentPadding = PaddingValues(horizontal = 13.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(groups) { g -> FilterChip(selected = group == g, onClick = { setGroup(g) }, label = { Text(g) }) }
        }
        Text(visible.size.toString() + " starter profiles", Modifier.padding(horizontal = 18.dp), color = MaterialTheme.colorScheme.onBackground.copy(alpha = .65f), fontSize = 11.sp)
        LazyColumn(contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(visible) { m ->
                Card(Modifier.fillMaxWidth().clickable { choose(m) }, shape = RoundedCornerShape(16.dp)) {
                    Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(42.dp).background(Sage, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) { Icon(Icons.Default.Spa, null, tint = Forest) }
                        Column(Modifier.weight(1f).padding(start = 11.dp)) {
                            Text(m.name, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                            Text(m.type + " · " + m.group, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .65f), fontSize = 11.sp)
                        }
                        Icon(Icons.Default.ChevronRight, null)
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailScreen(mod: Modifier, m: Microbe, back: () -> Unit) {
    val context = LocalContext.current
    Column(mod.fillMaxSize()) {
        TextButton(onClick = back) { Icon(Icons.Default.ArrowBack, null); Text(" Explorer") }
        Column(Modifier.verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
            Box(Modifier.fillMaxWidth().height(115.dp).background(Sage, RoundedCornerShape(20.dp)), contentAlignment = Alignment.Center) { Icon(Icons.Default.Eco, null, tint = Forest, modifier = Modifier.size(55.dp)) }
            Text(m.group.uppercase(), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 10.sp, modifier = Modifier.padding(top = 15.dp))
            Text(m.name, color = MaterialTheme.colorScheme.onBackground, fontWeight = FontWeight.Bold, fontSize = 27.sp)
            Text(m.type, color = MaterialTheme.colorScheme.onBackground.copy(alpha = .7f))
            Text("OVERVIEW", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 18.dp))
            Text(m.summary, color = MaterialTheme.colorScheme.onBackground)
            Text("DATA STATUS", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 18.dp))
            Text("Starter profile. Genome accessions and experimental measurements are not yet linked. Missing scientific values are not invented.", color = MaterialTheme.colorScheme.onBackground)
            Text("SOURCE DISCOVERY", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 18.dp))
            Text("Open live literature and taxonomy searches for this organism. Search results are external sources and should be checked for strain-level relevance.", color = MaterialTheme.colorScheme.onBackground, fontSize = 12.sp)
            Row(Modifier.fillMaxWidth().padding(vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    val url = "https://pubmed.ncbi.nlm.nih.gov/?term=" + Uri.encode(m.name)
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(11.dp)) { Text("Find papers", fontSize = 11.sp) }
                OutlinedButton(onClick = {
                    val url = "https://www.ncbi.nlm.nih.gov/taxonomy/?term=" + Uri.encode(m.name)
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(11.dp)) { Text("NCBI taxonomy", fontSize = 11.sp) }
            }
        }
    }
}

@Composable
private fun LabsScreen(mod: Modifier, mode: String, setMode: (String) -> Unit, env: String, setEnv: (String) -> Unit, temp: Float, setTemp: (Float) -> Unit, ph: Float, setPh: (Float) -> Unit, organism: Microbe, setOrganism: (Microbe) -> Unit) {
    val context = LocalContext.current
    var light by remember { mutableFloatStateOf(50f) }
    var salinity by remember { mutableFloatStateOf(1f) }
    var radiation by remember { mutableFloatStateOf(20f) }
    var gravity by remember { mutableFloatStateOf(0.01f) }
    var pressure by remember { mutableFloatStateOf(101f) }
    var water by remember { mutableFloatStateOf(50f) }
    var organismMenu by remember { mutableStateOf(false) }
    val spaceMode = mode == "Space"
    val tempRange = if (spaceMode) -100f..50f else 0f..50f
    Column(mod.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 17.dp)) {
        Heading("Interactive workspace", "Simulation lab")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Growth", "Space").forEach { item ->
                FilterChip(selected = mode == item, onClick = { setMode(item) }, label = { Text(item + " lab") })
            }
        }
        if (spaceMode) {
            Text("MISSION ENVIRONMENT", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.3.sp, modifier = Modifier.padding(top = 20.dp, bottom = 8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                listOf("ISS", "Moon", "Mars").forEach { item ->
                    FilterChip(selected = env == item, onClick = {
                        setEnv(item)
                        when(item) {
                            "ISS" -> { setTemp(22f); gravity = 0.01f; pressure = 101f; radiation = 20f; water = 50f }
                            "Moon" -> { setTemp(-20f); gravity = 0.16f; pressure = 0f; radiation = 80f; water = 1f }
                            else -> { setTemp(-30f); gravity = 0.38f; pressure = 0.6f; radiation = 65f; water = 5f }
                        }
                    }, label = { Text(item) })
                }
            }
            Text(when(env) { "ISS" -> "Orbital laboratory · microgravity scenario"; "Moon" -> "Lunar surface · low gravity scenario"; else -> "Martian surface · reduced pressure scenario" }, color = MaterialTheme.colorScheme.onBackground.copy(alpha = .7f), fontSize = 12.sp)
            Text("RESEARCH MISSIONS", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
            val missions = listOf(
                "Microgravity biology" to "Cell organisation and microbial behaviour",
                "Radiation biology" to "DNA repair and cellular stress responses",
                "Space agriculture" to "Microbial support for plant growth",
                "Planetary protection" to "Contamination control in exploration"
            )
            missions.chunked(2).forEach { pair ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    pair.forEach { mission ->
                        Card(Modifier.weight(1f).padding(bottom = 7.dp), shape = RoundedCornerShape(13.dp)) {
                            Column(Modifier.padding(11.dp)) {
                                Text(mission.first, color = MaterialTheme.colorScheme.primary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                Text(mission.second, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .72f), fontSize = 10.sp, lineHeight = 14.sp)
                            }
                        }
                    }
                }
            }
        } else {
            Text("Adjust culture conditions to explore an educational scenario.", color = MaterialTheme.colorScheme.onBackground.copy(alpha = .7f), fontSize = 12.sp, modifier = Modifier.padding(top = 10.dp))
        }
        Card(Modifier.fillMaxWidth().padding(top = 16.dp), shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = if (spaceMode) Color(0xFFECE8F1) else MaterialTheme.colorScheme.surface)) {
            Column(Modifier.padding(19.dp)) {
                Text("ORGANISM IN FOCUS", color = Forest, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                Box {
                    TextButton(onClick = { organismMenu = true }, contentPadding = PaddingValues(horizontal = 0.dp, vertical = 4.dp)) {
                        Text(organism.name, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Ink)
                        Icon(Icons.Default.ArrowDropDown, null, tint = Forest)
                    }
                    DropdownMenu(expanded = organismMenu, onDismissRequest = { organismMenu = false }) {
                        microbes.forEach { candidate ->
                            DropdownMenuItem(text = { Column {
                                Text(candidate.name, fontWeight = FontWeight.SemiBold)
                                Text(candidate.group + " · " + candidate.type, fontSize = 10.sp, color = Muted)
                            } }, onClick = { setOrganism(candidate); organismMenu = false })
                        }
                    }
                }
                Text("Choose an organism for this scenario", color = Muted, fontSize = 10.sp)
                HorizontalDivider(Modifier.padding(top = 13.dp), color = Ink.copy(alpha = .1f))
                Text(if (spaceMode) "ENVIRONMENTAL CONTROLS" else "CULTURE CONDITIONS", color = Forest, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 13.dp))
                Text("Temperature · " + temp.toInt() + " °C", fontWeight = FontWeight.SemiBold)
                Slider(value = temp.coerceIn(tempRange.start, tempRange.endInclusive), onValueChange = setTemp, valueRange = tempRange)
                if (!spaceMode) {
                    Text("pH · " + "%.1f".format(ph), fontWeight = FontWeight.SemiBold)
                    Slider(value = ph, onValueChange = setPh, valueRange = 4f..10f)
                    Text("Light intensity · " + light.toInt() + "%", fontWeight = FontWeight.SemiBold)
                    Slider(value = light, onValueChange = { light = it }, valueRange = 0f..100f)
                    Text("Salinity · " + "%.1f".format(salinity) + " PSU", fontWeight = FontWeight.SemiBold)
                    Slider(value = salinity, onValueChange = { salinity = it }, valueRange = 0f..10f)
                } else {
                    Text("Radiation exposure · " + radiation.toInt() + " relative units", fontWeight = FontWeight.SemiBold)
                    Slider(value = radiation, onValueChange = { radiation = it }, valueRange = 0f..100f)
                    Text("Gravity · " + "%.2f".format(gravity) + " g", fontWeight = FontWeight.SemiBold)
                    Slider(value = gravity, onValueChange = { gravity = it }, valueRange = 0f..1f)
                    Text("Pressure · " + pressure.toInt() + " kPa (scenario)", fontWeight = FontWeight.SemiBold)
                    Slider(value = pressure, onValueChange = { pressure = it }, valueRange = 0f..110f)
                    Text("Available water · " + water.toInt() + "%", fontWeight = FontWeight.SemiBold)
                    Slider(value = water, onValueChange = { water = it }, valueRange = 0f..100f)
                }
                TextButton(onClick = {
                    if (spaceMode) {
                        when(env) {
                            "ISS" -> { setTemp(22f); gravity = 0.01f; pressure = 101f; radiation = 20f; water = 50f }
                            "Moon" -> { setTemp(-20f); gravity = 0.16f; pressure = 0f; radiation = 80f; water = 1f }
                            else -> { setTemp(-30f); gravity = 0.38f; pressure = 0.6f; radiation = 65f; water = 5f }
                        }
                    } else { setTemp(25f); setPh(7f); light = 50f; salinity = 1f }
                }, modifier = Modifier.align(Alignment.End)) { Icon(Icons.Default.Refresh, null); Text("Reset scenario") }
            }
        }
        if (!spaceMode) {
            Text("GROWTH & VIABILITY DATA", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp, modifier = Modifier.padding(top = 18.dp, bottom = 8.dp))
            Text("Open published experimental datasets with measured growth curves and, where reported, viable-count data. Each study has its own strain and culture conditions; do not treat it as a universal species profile.", color = MaterialTheme.colorScheme.onBackground.copy(alpha = .72f), fontSize = 11.sp, lineHeight = 16.sp)
            Card(Modifier.fillMaxWidth().padding(top = 9.dp), shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.padding(14.dp)) {
                    Text("mGrowthDB · public microbial growth database", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    Text("7,749 public data traces across 999 experiments. Supports visualization, comparison and downloads; available measurements include optical density, CFU, flow cytometry and other methods.", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .72f), fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 5.dp))
                    Button(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://mgrowthdb.gbiomed.kuleuven.be/search/"))) }, modifier = Modifier.padding(top = 8.dp), shape = RoundedCornerShape(10.dp)) { Text("Browse growth & viability datasets") }
                }
            }
            Card(Modifier.fillMaxWidth().padding(top = 8.dp), shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.padding(14.dp)) {
                    Text("E. coli BW25113 · growth curves", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    Text("mGrowthDB study SMGDB00000021. OD600 time-series from defined-medium experiments; open its visualization page to inspect and compare measured curves.", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .72f), fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 5.dp))
                    OutlinedButton(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://mgrowthdb.gbiomed.kuleuven.be/study/SMGDB00000021/visualize/"))) }, modifier = Modifier.padding(top = 8.dp), shape = RoundedCornerShape(10.dp)) { Text("View measured growth graphs") }
                }
            }
            Card(Modifier.fillMaxWidth().padding(top = 8.dp), shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.padding(14.dp)) {
                    Text("Growth + viable plate counts", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    Text("mGrowthDB study SMGDB00000031 includes OD600, pH and plate-count measurements (CFU/mL), including E. coli NCM3722 and other bacterial strains. This is the viability dataset entry; strain-level details must be checked before comparison.", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .72f), fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 5.dp))
                    OutlinedButton(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://mgrowthdb.gbiomed.kuleuven.be/search/"))) }, modifier = Modifier.padding(top = 8.dp), shape = RoundedCornerShape(10.dp)) { Text("Find study SMGDB00000031") }
                }
            }
            Card(Modifier.fillMaxWidth().padding(top = 8.dp), shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.padding(14.dp)) {
                    Text("Space microbiology · NASA OSDR", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    Text("OSD-628 reports Penicillium rubens biofilm formation, growth and gene expression under different materials and environmental conditions in microgravity. OSD-728 covers simulated-microgravity stress responses in E. coli (omics data, not a direct viability curve).", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .72f), fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 5.dp))
                    OutlinedButton(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://osdr.nasa.gov/bio/repo/search"))) }, modifier = Modifier.padding(top = 8.dp), shape = RoundedCornerShape(10.dp)) { Text("Explore NASA space-biology datasets") }
                }
            }
            Card(Modifier.fillMaxWidth().padding(top = 8.dp), shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.padding(14.dp)) {
                    Text("Multi-species growth dataset", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    Text("11,686 growth curves across six bacterial species and hundreds of defined media, including E. coli and Lactiplantibacillus plantarum. Published in Scientific Data (2026); data are hosted on Figshare.", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .72f), fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 5.dp))
                    OutlinedButton(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.nature.com/articles/s41597-026-07990-x"))) }, modifier = Modifier.padding(top = 8.dp), shape = RoundedCornerShape(10.dp)) { Text("View dataset publication") }
                }
            }
            Text("Graph integrity: MICROVERSE must plot raw or processed experimental measurements with their units, replicates and source metadata. OD600 is a turbidity proxy, not a direct viable-cell count. CFU/mL or another validated viability assay must be shown separately. No synthetic curve is presented as experimental evidence.", color = MaterialTheme.colorScheme.onBackground.copy(alpha = .72f), fontSize = 10.sp, lineHeight = 15.sp, modifier = Modifier.padding(top = 10.dp, bottom = 4.dp))
        }
        Card(Modifier.fillMaxWidth().padding(top = 14.dp, bottom = 24.dp), colors = CardDefaults.cardColors(containerColor = Sage), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.padding(18.dp)) {
                Text("MODEL STATUS", color = Forest, fontWeight = FontWeight.Bold, fontSize = 10.sp, letterSpacing = 1.2.sp)
                Text("Scenario settings captured", color = Ink, fontWeight = FontWeight.Bold, fontSize = 19.sp)
                Text("Your environmental inputs are captured for this session. Validated organism-specific growth and survival predictions will appear only when suitable experimental models and source datasets are connected.", color = Ink, fontSize = 12.sp, lineHeight = 19.sp, modifier = Modifier.padding(top = 7.dp))
                Text("Scenario configurator · Not a validated biological forecast", color = Forest, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 10.dp))
            }
        }
    }
}

@Composable
private fun ResearchScreen(mod: Modifier, note: String, setNote: (String) -> Unit) {
    val context = LocalContext.current
    val preferences = remember { context.getSharedPreferences("microverse_preferences", android.content.Context.MODE_PRIVATE) }
    LaunchedEffect(Unit) { if (note.isEmpty()) setNote(preferences.getString("research_note", "") ?: "") }
    Column(mod.fillMaxSize()) {
        Heading("Evidence and references", "Research desk")
        LazyColumn(contentPadding = PaddingValues(horizontal = 14.dp, vertical = 4.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(resources) { r ->
                Card(Modifier.fillMaxWidth().clickable { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(r.url))) }, shape = RoundedCornerShape(15.dp)) {
                    Row(Modifier.padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.MenuBook, null, tint = MaterialTheme.colorScheme.primary)
                        Column(Modifier.weight(1f).padding(start = 11.dp)) {
                            Text(r.name, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                            Text(r.detail, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .65f))
                        }
                        Icon(Icons.Default.OpenInNew, null)
                    }
                }
            }
            item {
                Card(Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 18.dp), shape = RoundedCornerShape(17.dp)) {
                    Column(Modifier.padding(15.dp)) {
                        Text("RESEARCH NOTEBOOK", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                        OutlinedTextField(note, { value -> setNote(value); preferences.edit().putString("research_note", value).apply() }, Modifier.fillMaxWidth().padding(top = 7.dp), placeholder = { Text("Write a research note...") }, minLines = 3)
                        Text("Research notes are saved on this device.", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f), fontSize = 10.sp)
                    }
                }
            }
        }
    }
}


@Composable
private fun CompareScreen(mod: Modifier, organisms: List<Microbe>) {
    var first by remember { mutableStateOf(organisms[0]) }
    var second by remember { mutableStateOf(organisms[1]) }
    var firstMenu by remember { mutableStateOf(false) }
    var secondMenu by remember { mutableStateOf(false) }

    Column(mod.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
        Heading("Side-by-side analysis", "Compare organisms")
        Text("Choose any two starter records to compare their catalogue information.", color = MaterialTheme.colorScheme.onBackground.copy(alpha = .7f), fontSize = 12.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 14.dp)) {
            Column(Modifier.weight(1f)) {
                Text("ORGANISM A", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Box {
                    OutlinedButton(onClick = { firstMenu = true }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                        Text(first.name, maxLines = 1, fontSize = 10.sp)
                        Icon(Icons.Default.ArrowDropDown, null)
                    }
                    DropdownMenu(expanded = firstMenu, onDismissRequest = { firstMenu = false }) {
                        organisms.forEach { item -> DropdownMenuItem(text = { Text(item.name, fontSize = 12.sp) }, onClick = { first = item; firstMenu = false }) }
                    }
                }
            }
            Column(Modifier.weight(1f)) {
                Text("ORGANISM B", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Box {
                    OutlinedButton(onClick = { secondMenu = true }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                        Text(second.name, maxLines = 1, fontSize = 10.sp)
                        Icon(Icons.Default.ArrowDropDown, null)
                    }
                    DropdownMenu(expanded = secondMenu, onDismissRequest = { secondMenu = false }) {
                        organisms.forEach { item -> DropdownMenuItem(text = { Text(item.name, fontSize = 12.sp) }, onClick = { second = item; secondMenu = false }) }
                    }
                }
            }
        }
        val rows = listOf(
            "Life group" to (first.group to second.group),
            "Organism type" to (first.type to second.type),
            "Overview" to (first.summary to second.summary)
        )
        rows.forEach { (label, values) ->
            Card(Modifier.fillMaxWidth().padding(top = 12.dp), shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.padding(14.dp)) {
                    Text(label.uppercase(), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 10.sp, letterSpacing = 1.sp)
                    Row(Modifier.fillMaxWidth().padding(top = 9.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(values.first, modifier = Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurface, fontSize = 12.sp, lineHeight = 18.sp)
                        Text(values.second, modifier = Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurface, fontSize = 12.sp, lineHeight = 18.sp)
                    }
                }
            }
        }
        Card(Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 24.dp), colors = CardDefaults.cardColors(containerColor = Sage), shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.padding(14.dp)) {
                Text("DATA AVAILABILITY", color = Forest, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                Text("This comparison uses curated catalogue descriptions. Quantitative growth and stress comparisons will be shown only when comparable, sourced datasets are available.", color = Ink, fontSize = 12.sp, lineHeight = 18.sp, modifier = Modifier.padding(top = 6.dp))
            }
        }
    }
}
