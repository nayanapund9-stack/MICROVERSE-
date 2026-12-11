package com.microverse.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
    Microbe("Influenza A virus", "Viruses", "RNA virus", "An enveloped RNA virus studied in virology and public health.")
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
                Row(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface).padding(horizontal = 18.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("✳  MICROVERSE", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                        Text("MICROBIAL SYSTEMS EXPLORER", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f), fontSize = 9.sp, letterSpacing = 1.sp)
                    }
                    IconButton(onClick = { dark = !dark }) { Icon(if (dark) Icons.Default.LightMode else Icons.Default.DarkMode, "Toggle theme") }
                }
            },
            bottomBar = {
                NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                    listOf("Home", "Explorer", "Labs", "Research").forEach { item ->
                        NavigationBarItem(selected = tab == item, onClick = { selected = null; tab = item }, icon = {
                            Icon(when(item) { "Home" -> Icons.Default.Home; "Explorer" -> Icons.Default.Science; "Labs" -> Icons.Default.BubbleChart; else -> Icons.Default.MenuBook }, item)
                        }, label = { Text(item) })
                    }
                }
            }
        ) { pad ->
            when (tab) {
                "Home" -> HomeScreen(Modifier.padding(pad), { tab = "Explorer" }, { tab = "Labs" })
                "Explorer" -> if (selected == null) ExplorerScreen(Modifier.padding(pad), query, { query = it }, group, { group = it }, visible) { selected = it } else DetailScreen(Modifier.padding(pad), selected!!) { selected = null }
                "Labs" -> LabsScreen(Modifier.padding(pad), labMode, { labMode = it }, environment, { environment = it }, temp, { temp = it }, ph, { ph = it }, selected?.name ?: "Anabaena sp.")
                else -> ResearchScreen(Modifier.padding(pad), note, { note = it })
            }
        }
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
    LazyColumn(mod.fillMaxSize(), contentPadding = PaddingValues(bottom = 20.dp)) {
        item {
            Column(Modifier.fillMaxWidth().background(Sage).padding(23.dp)) {
                Text("A BOTANICAL MICROBIAL WORKSPACE", color = Forest, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Spacer(Modifier.height(18.dp))
                Text("Explore the\nMicrobial universe.", color = Ink, fontSize = 33.sp, lineHeight = 39.sp, fontWeight = FontWeight.Bold)
                Text("Explore organisms, configure environmental scenarios and connect to scientific repositories.", color = Muted, fontSize = 13.sp, modifier = Modifier.padding(top = 10.dp))
                Row(Modifier.padding(top = 18.dp), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                    Button(onClick = explore, colors = ButtonDefaults.buttonColors(containerColor = Forest)) { Text("Explore library") }
                    OutlinedButton(onClick = labs) { Text("Open labs") }
                }
            }
        }
        item { Heading("Your research space", "Microbial universe") }
        item {
            Row(Modifier.padding(horizontal = 15.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard("06", "Organism groups", Modifier.weight(1f))
                StatCard(microbes.size.toString(), "Starter profiles", Modifier.weight(1f))
            }
        }
        item {
            Card(Modifier.fillMaxWidth().padding(15.dp), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.padding(17.dp)) {
                    Text("SPACE MICROBIOLOGY", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                    Text("Life beyond Earth", fontSize = 21.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    Text("Explore ISS, lunar and Mars scenarios. Validated organism-specific predictions are not yet connected.", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .7f), fontSize = 12.sp)
                }
            }
        }
        item { Text("Scientific integrity: starter profiles are catalogue examples, not complete datasets. Predictions require sourced parameters and experimental validation.", Modifier.padding(horizontal = 20.dp), color = MaterialTheme.colorScheme.onBackground.copy(alpha = .65f), fontSize = 11.sp) }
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
        }
    }
}

@Composable
private fun LabsScreen(mod: Modifier, mode: String, setMode: (String) -> Unit, env: String, setEnv: (String) -> Unit, temp: Float, setTemp: (Float) -> Unit, ph: Float, setPh: (Float) -> Unit, organism: String) {
    Column(mod.fillMaxSize().verticalScroll(rememberScrollState()).padding(17.dp)) {
        Heading("Scenario workspace", "Simulation labs")
        Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
            listOf("Growth", "Space").forEach { FilterChip(selected = mode == it, onClick = { setMode(it) }, label = { Text(it + " lab") }) }
        }
        if (mode == "Space") {
            Text("Environment", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp))
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("ISS", "Moon", "Mars").forEach { FilterChip(selected = env == it, onClick = { setEnv(it) }, label = { Text(it) }) }
            }
            Text(when(env) { "ISS" -> "Orbital microgravity scenario"; "Moon" -> "Lunar surface scenario"; else -> "Martian surface scenario" }, color = MaterialTheme.colorScheme.onBackground.copy(alpha = .7f), fontSize = 12.sp)
        }
        Card(Modifier.fillMaxWidth().padding(top = 14.dp), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(17.dp)) {
                Text("SELECTED ORGANISM", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                Text(organism, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                Spacer(Modifier.height(12.dp))
                Text("Temperature · " + temp.toInt() + " °C", fontWeight = FontWeight.SemiBold)
                Slider(temp, setTemp, valueRange = -100f..100f)
                Text("pH · " + "%.1f".format(ph), fontWeight = FontWeight.SemiBold)
                Slider(ph, setPh, valueRange = 0f..14f)
            }
        }
        Card(Modifier.fillMaxWidth().padding(top = 13.dp), colors = CardDefaults.cardColors(containerColor = Sage), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text("MODEL STATUS", color = Forest, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                Text("Scenario settings captured", color = Ink, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Growth probability and survival percentages are not shown until validated organism-specific models and source datasets are connected.", color = Ink, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun ResearchScreen(mod: Modifier, note: String, setNote: (String) -> Unit) {
    val context = LocalContext.current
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
                        OutlinedTextField(note, setNote, Modifier.fillMaxWidth().padding(top = 7.dp), placeholder = { Text("Write a research note...") }, minLines = 3)
                        Text("Notes remain during this app session.", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f), fontSize = 10.sp)
                    }
                }
            }
        }
    }
}
