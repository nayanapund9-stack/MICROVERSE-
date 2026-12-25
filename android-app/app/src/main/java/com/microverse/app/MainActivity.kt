package com.microverse.app

import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONObject
import java.net.URLEncoder
import java.net.URL
import java.net.HttpURLConnection
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers
import androidx.compose.ui.layout.ContentScale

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
    Microbe("Influenza A virus", "Viruses", "RNA virus", "An enveloped RNA virus studied in virology and public health."),
    Microbe("Lactiplantibacillus plantarum", "Bacteria", "Lactic acid bacterium", "A lactic acid bacterium studied in food fermentation and plant-associated microbiomes."),
    Microbe("Streptococcus thermophilus", "Bacteria", "Lactic acid bacterium", "A starter-culture bacterium used in dairy fermentation research."),
    Microbe("Pseudomonas aeruginosa", "Bacteria", "Bacterium", "An opportunistic pathogen and model for studying biofilms and environmental adaptation."),
    Microbe("Rhodococcus erythropolis", "Bacteria", "Actinobacterium", "An environmental bacterium studied for hydrocarbon transformation and bioremediation."),
    Microbe("Thermus aquaticus", "Bacteria", "Thermophilic bacterium", "A thermophile known for enzymes used in molecular biology."),
    Microbe("Sulfolobus acidocaldarius", "Archaea", "Thermoacidophilic archaeon", "An archaeal model adapted to hot and acidic environments."),
    Microbe("Nostoc sp.", "Bacteria", "Cyanobacterium", "A filamentous nitrogen-fixing cyanobacterium found in diverse terrestrial and aquatic habitats."),
    Microbe("Synechococcus elongatus", "Bacteria", "Cyanobacterium", "A model photosynthetic cyanobacterium used in circadian and carbon-fixation research."),
    Microbe("Euglena gracilis", "Protozoa", "Flagellate", "A photosynthetic flagellate studied in cell biology and environmental responses."),
    Microbe("Tetrahymena thermophila", "Protozoa", "Ciliate", "A ciliate model used in genetics, cell biology and genome research.")
)

private fun profileSections(m: Microbe): List<Pair<String, String>> {
    val common = when (m.name) {
        "Anabaena sp." -> listOf(
            "CLASSIFICATION" to "Domain Bacteria · Phylum Cyanobacteriota · Class Cyanophyceae. Anabaena is a genus of filamentous, oxygenic cyanobacteria; species-level identification requires microscopy and/or sequence data.",
            "MORPHOLOGY" to "Unbranched filaments of bead-like vegetative cells. Some species form larger, thick-walled heterocysts for nitrogen fixation and akinetes for persistence.",
            "HABITAT" to "Freshwater, wet soils and symbiotic associations. Distribution and bloom formation depend on nutrients, temperature, light and hydrology.",
            "METABOLISM" to "Oxygenic photosynthesis fixes inorganic carbon. Heterocyst-forming species can fix atmospheric nitrogen using nitrogenase in specialized cells.",
            "GROWTH CONDITIONS" to "Photoautotrophic growth requires light, inorganic carbon, water and mineral nutrients. Temperature, pH, nitrogen availability and strain identity strongly affect growth.",
            "STRESS & SPACE RESEARCH" to "Cyanobacteria are studied for closed-loop life-support concepts, oxygen production and resource cycling. Space performance must be evaluated strain by strain; terrestrial stress tolerance is not proof of Mars survival.",
            "RESEARCH NOTES" to "The catalogue entry is genus-level, not a verified strain record. Link a culture-collection identifier or genome accession before treating measurements as organism-specific."
        )
        "Deinococcus radiodurans" -> listOf(
            "CLASSIFICATION" to "Domain Bacteria · Phylum Deinococcota · Class Deinococci · Order Deinococcales.",
            "MORPHOLOGY" to "Typically spherical cells occurring in pairs or tetrads; a Gram-positive cell-envelope organization and distinctive pigmentation are commonly described.",
            "HABITAT" to "Isolated from diverse environmental materials, including soil, dust and irradiated or desiccated samples. Isolation source does not imply that a site is uniformly radioactive.",
            "METABOLISM" to "Heterotrophic, generally aerobic metabolism; uses organic substrates for energy and carbon.",
            "GROWTH CONDITIONS" to "Laboratory growth is commonly studied under moderate temperatures and nutrient-rich media. Exact optima vary by strain and medium.",
            "STRESS & SPACE RESEARCH" to "A model for studying survival after ionizing radiation and desiccation. Research focuses on protection from oxidative damage, manganese-associated antioxidant chemistry, protein protection and efficient DNA repair.",
            "RESEARCH NOTES" to "Useful for comparative astrobiology questions, but a laboratory stress-resistance phenotype does not establish survival on Mars or in the Chernobyl environment. See PubMed and NCBI genome records for strain-specific evidence."
        )
        "Escherichia coli" -> listOf(
            "CLASSIFICATION" to "Domain Bacteria · Phylum Pseudomonadota · Class Gammaproteobacteria · Family Enterobacteriaceae.",
            "MORPHOLOGY" to "Gram-negative, non-spore-forming rods; motility and surface structures vary among strains.",
            "HABITAT" to "Commonly associated with the intestinal tract of warm-blooded animals; environmental isolates also occur in water and soil.",
            "METABOLISM" to "Facultative anaerobe with versatile respiratory and fermentative pathways; widely used in molecular genetics.",
            "GROWTH CONDITIONS" to "Growth depends on strain, medium, temperature, pH and oxygen availability. Laboratory reference strains are not interchangeable with clinical isolates.",
            "STRESS & SPACE RESEARCH" to "Used in spaceflight studies of microbial physiology, gene expression and stress responses. Findings are condition- and strain-dependent.",
            "RESEARCH NOTES" to "Use NCBI strain-specific genome records and published experimental metadata when comparing growth."
        )
        "Bacillus subtilis" -> listOf(
            "CLASSIFICATION" to "Domain Bacteria · Phylum Bacillota · Class Bacilli · Family Bacillaceae.",
            "MORPHOLOGY" to "Gram-positive rods; many strains are motile and can form resistant endospores under nutrient limitation.",
            "HABITAT" to "Commonly found in soil, plant-associated environments and decomposing organic matter.",
            "METABOLISM" to "Primarily aerobic or facultatively anaerobic heterotrophy, depending on strain and conditions.",
            "GROWTH CONDITIONS" to "Laboratory growth is influenced by carbon source, aeration, temperature and sporulation state.",
            "STRESS & SPACE RESEARCH" to "Spores provide a model for studying persistence under environmental stress. Spore resistance is distinct from vegetative-cell resistance.",
            "RESEARCH NOTES" to "Record whether a study measures spores or vegetative cells; these are biologically different states."
        )
        "Pseudomonas aeruginosa" -> listOf(
            "CLASSIFICATION" to "Domain Bacteria · Phylum Pseudomonadota · Class Gammaproteobacteria · Family Pseudomonadaceae.",
            "MORPHOLOGY" to "Gram-negative motile rods; can form structured surface-associated communities called biofilms.",
            "HABITAT" to "Water, soil and built environments; also an opportunistic human pathogen.",
            "METABOLISM" to "Metabolically versatile aerobic respiratory organism with diverse organic-substrate use.",
            "GROWTH CONDITIONS" to "Growth and biofilm phenotypes depend strongly on strain, nutrients, oxygen, temperature and surface conditions.",
            "STRESS & SPACE RESEARCH" to "Biofilm formation and altered microbial behavior have been examined in spaceflight-related research. Results should not be generalized to all strains.",
            "RESEARCH NOTES" to "Educational profile only. This organism is an opportunistic pathogen; the app does not provide culturing or pathogenicity protocols."
        )
        "Halobacterium salinarum" -> listOf(
            "CLASSIFICATION" to "Domain Archaea · Phylum Euryarchaeota (traditional classification) · extreme halophilic archaeon.",
            "MORPHOLOGY" to "Pleomorphic archaeal cells with a proteinaceous surface layer; pigmentation can be red-purple due to carotenoid pigments.",
            "HABITAT" to "Hypersaline lakes, salt ponds and crystallizer environments.",
            "METABOLISM" to "Aerobic heterotrophy; some strains use bacteriorhodopsin-driven light energy to support ATP generation.",
            "GROWTH CONDITIONS" to "Requires very high salt concentrations; osmotic balance is central to its physiology.",
            "STRESS & SPACE RESEARCH" to "Studied for salt adaptation, light-driven energy capture and the limits of life in extreme environments.",
            "RESEARCH NOTES" to "Salinity tolerance is species- and strain-specific; do not equate this organism with all archaea."
        )
        "Saccharomyces cerevisiae" -> listOf(
            "CLASSIFICATION" to "Domain Eukarya · Kingdom Fungi · Phylum Ascomycota · budding yeast.",
            "MORPHOLOGY" to "Unicellular oval cells reproducing mainly by budding; some strains form pseudohyphae under particular conditions.",
            "HABITAT" to "Plant surfaces, fruit, soil and human-associated food fermentation environments.",
            "METABOLISM" to "Facultative fermentative metabolism; can ferment sugars to ethanol and carbon dioxide.",
            "GROWTH CONDITIONS" to "Growth depends on sugar availability, nitrogen, oxygen, pH, temperature and strain background.",
            "STRESS & SPACE RESEARCH" to "A major eukaryotic model for cell-cycle, DNA-damage, radiation and spaceflight biology.",
            "RESEARCH NOTES" to "Use a defined strain and medium when interpreting published growth data."
        )
        "Chlorella vulgaris" -> listOf(
            "CLASSIFICATION" to "Domain Eukarya · green microalga in Chlorophyta; taxonomy and strain assignment should be checked against culture-collection records.",
            "MORPHOLOGY" to "Small, non-motile, usually spherical unicellular photosynthetic cells with chloroplasts.",
            "HABITAT" to "Freshwater and terrestrial moist habitats; some strains are maintained in controlled photobioreactors.",
            "METABOLISM" to "Oxygenic photosynthesis with carbon fixation; mixotrophy has been reported for some strains under suitable conditions.",
            "GROWTH CONDITIONS" to "Light spectrum/intensity, carbon supply, nitrogen, phosphorus, temperature and mixing influence biomass productivity.",
            "STRESS & SPACE RESEARCH" to "Investigated for oxygen generation, nutrient recycling and biomass production in bioregenerative life-support concepts.",
            "RESEARCH NOTES" to "Growth comparisons require matched light, carbon and nutrient conditions."
        )
        else -> listOf(
            "CLASSIFICATION" to "${m.group} · ${m.type}. Confirm the current taxonomic placement against NCBI Taxonomy or an appropriate specialist database; names can change as classification is revised.",
            "MORPHOLOGY" to "Cell shape, arrangement, cell envelope and reproductive structures vary across species and strains. Consult microscopy descriptions for the exact isolate.",
            "HABITAT" to m.summary + " Habitat records should be interpreted at the species and strain level.",
            "METABOLISM" to "Metabolic capabilities depend on the organism and strain. Use published biochemical characterization or genome annotation rather than inferring pathways from the group name.",
            "GROWTH CONDITIONS" to "Temperature, pH, oxygen, salinity, nutrients and light requirements are strain-specific. No single numeric optimum is assigned here without a traceable source.",
            "STRESS & SPACE RESEARCH" to "Potential relevance to extreme-environment or space-biology research must be supported by organism-specific studies. A scenario slider is not evidence of survival.",
            "RESEARCH NOTES" to "This is an educational overview. Link a culture-collection strain, NCBI Taxonomy record and relevant paper before using quantitative claims."
        )
    }
    return common
}

private suspend fun loadCommonsImage(searchTerm: String): androidx.compose.ui.graphics.ImageBitmap? =
    withContext(Dispatchers.IO) {
        try {
            val q = URLEncoder.encode(searchTerm, "UTF-8")
            val api = "https://commons.wikimedia.org/w/api.php?action=query&generator=search&gsrsearch=$q&gsrnamespace=6&gsrlimit=1&prop=imageinfo&iiprop=url&iiurlwidth=1400&format=json"
            val connection = (URL(api).openConnection() as HttpURLConnection).apply {
                connectTimeout = 8000; readTimeout = 8000
                setRequestProperty("User-Agent", "MICROVERSE-EducationalApp/1.0 (Android)")
            }
            val imageUrl = try {
                val json = JSONObject(connection.inputStream.bufferedReader().use { it.readText() })
                val pages = json.optJSONObject("query")?.optJSONObject("pages")
                val keys = pages?.keys()
                val first = if (keys != null && keys.hasNext()) pages.optJSONObject(keys.next()) else null
                first?.optJSONArray("imageinfo")?.optJSONObject(0)?.optString("thumburl")?.takeIf { it.startsWith("https://") }
                    ?: first?.optJSONArray("imageinfo")?.optJSONObject(0)?.optString("url")?.takeIf { it.startsWith("https://") }
            } finally { connection.disconnect() }
            if (imageUrl == null) null else {
                val img = (URL(imageUrl).openConnection() as HttpURLConnection).apply {
                    connectTimeout = 10000; readTimeout = 10000
                    setRequestProperty("User-Agent", "MICROVERSE-EducationalApp/1.0 (Android)")
                }
                try { img.inputStream.use { BitmapFactory.decodeStream(it)?.asImageBitmap() } }
                finally { img.disconnect() }
            }
        } catch (_: Exception) { null }
    }

@Composable
private fun ReferenceImageCard(query: String, label: String, height: androidx.compose.ui.unit.Dp = 170.dp) {
    var bitmap by remember(query) { mutableStateOf<androidx.compose.ui.graphics.ImageBitmap?>(null) }
    LaunchedEffect(query) { bitmap = loadCommonsImage(query) }
    Box(Modifier.fillMaxWidth().height(height).background(Sage, RoundedCornerShape(20.dp))) {
        if (bitmap != null) Image(bitmap!!, contentDescription = label, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        else Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Reference image loading · requires internet", color = Forest, fontSize = 11.sp)
        }
        Box(Modifier.fillMaxWidth().align(Alignment.BottomStart).background(Color.Black.copy(alpha = .55f)).padding(10.dp)) {
            Text(label, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

private data class Resource(val name: String, val detail: String, val url: String)
private val resources = listOf(
    Resource("PubMed", "Biomedical and life-science literature", "https://pubmed.ncbi.nlm.nih.gov/"),
    Resource("Europe PMC", "Life-science publications", "https://europepmc.org/"),
    Resource("NCBI Datasets", "Genome and organism datasets", "https://www.ncbi.nlm.nih.gov/datasets/"),
    Resource("NCBI GEO", "Functional genomics experiments", "https://www.ncbi.nlm.nih.gov/geo/"),
    Resource("NASA OSDR", "Space biology data and omics studies", "https://osdr.nasa.gov/"),
    Resource("NASA Technical Reports", "NASA research and technical documents", "https://ntrs.nasa.gov/"),
    Resource("MGnify", "Microbiome analysis and sequence data", "https://www.ebi.ac.uk/metagenomics/"),
    Resource("Protein Data Bank", "3D structures of biological macromolecules", "https://www.rcsb.org/"),
    Resource("Zenodo · bacterial stress-response dataset", "Measured growth rates for 12 bacterial taxa across temperature, pH and salinity gradients · DOI: 10.5281/zenodo.14285702", "https://zenodo.org/records/14285702"),
    Resource("Environmental performance curves · paper", "Peer-reviewed analysis of bacterial growth responses to temperature, pH and salinity", "https://pmc.ncbi.nlm.nih.gov/articles/PMC11741915/"),
    Resource("E. coli temperature-response dataset", "E. coli BW25113 optical-density measurements at 24 hours across temperature and antibiotic conditions; endpoint data, not a time-series growth curve.", "https://zenodo.org/records/4958685")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MicroverseApp() {
    val context = LocalContext.current
    val preferences = remember { context.getSharedPreferences("microverse_preferences", android.content.Context.MODE_PRIVATE) }
    var dark by remember { mutableStateOf(preferences.getBoolean("dark_mode", false)) }
    var tab by remember { mutableStateOf("Home") }
    var query by remember { mutableStateOf("") }
    var group by remember { mutableStateOf("All") }
    var selected by remember { mutableStateOf<Microbe?>(null) }
    var selectedOrganism by remember {
        mutableStateOf(microbes.firstOrNull { it.name == preferences.getString("selected_organism", null) } ?: microbes.first())
    }
    var temp by remember { mutableFloatStateOf(25f) }
    var ph by remember { mutableFloatStateOf(7f) }
    var labMode by remember { mutableStateOf("Growth") }
    var environment by remember { mutableStateOf("ISS") }
    var note by remember { mutableStateOf(preferences.getString("research_note", "") ?: "") }
    LaunchedEffect(dark) { preferences.edit().putBoolean("dark_mode", dark).apply() }
    LaunchedEffect(note) { preferences.edit().putString("research_note", note).apply() }
    LaunchedEffect(selectedOrganism.name) { preferences.edit().putString("selected_organism", selectedOrganism.name).apply() }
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
                    listOf("Home", "Explorer", "Labs", "Research").forEach { item ->
                        NavigationBarItem(selected = tab == item, onClick = { tab = item }, icon = {
                            Icon(when(item) { "Home" -> Icons.Default.Home; "Explorer" -> Icons.Default.Science; "Labs" -> Icons.Default.BubbleChart; else -> Icons.Default.MenuBook }, item)
                        }, label = { Text(item) })
                    }
                }
            }
        ) { pad ->
            when (tab) {
                "Home" -> HomeScreen(Modifier.padding(pad), { tab = "Explorer" }, { tab = "Labs" })
                "Explorer" -> if (selected == null) ExplorerScreen(Modifier.padding(pad), query, { query = it }, group, { group = it }, visible) { selectedOrganism = it; selected = it } else DetailScreen(Modifier.padding(pad), selected!!) { selected = null }
                "Labs" -> LabsHubScreen(Modifier.padding(pad), labMode, { labMode = it }, environment, { environment = it }, selectedOrganism, { selectedOrganism = it })
                else -> ResearchScreen(Modifier.padding(pad), note, { note = it })
            }
        }
    }
}


@Composable
private fun MicroverseLogo(modifier: Modifier = Modifier) {
    Canvas(modifier.background(Color(0xFF103D31), RoundedCornerShape(14.dp)).padding(2.dp)) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = size.minDimension * .31f
        val center = androidx.compose.ui.geometry.Offset(cx, cy - r * .05f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFD9E9A7), Color(0xFF79B96C), Color(0xFF1E604A)),
                center = androidx.compose.ui.geometry.Offset(cx - r * .25f, cy - r * .3f),
                radius = r * 2.1f
            ), radius = r, center = center
        )
        // Microbial textures within the planet.
        listOf(
            androidx.compose.ui.geometry.Offset(cx-r*.55f,cy-r*.18f),
            androidx.compose.ui.geometry.Offset(cx+r*.25f,cy-r*.48f),
            androidx.compose.ui.geometry.Offset(cx+r*.48f,cy+r*.12f),
            androidx.compose.ui.geometry.Offset(cx-r*.12f,cy+r*.43f),
            androidx.compose.ui.geometry.Offset(cx-r*.42f,cy+r*.25f)
        ).forEachIndexed { i, p ->
            drawCircle(if (i % 2 == 0) Color(0xFF174F3C) else Color(0xFFE8E9A6), r*.095f, p)
        }
        rotate(-28f, center) {
            drawOval(Color(0xFFE6D78B), topLeft = androidx.compose.ui.geometry.Offset(cx-size.width*.47f,cy-size.height*.17f),
                size = androidx.compose.ui.geometry.Size(size.width*.94f,size.height*.34f), style = Stroke(width=size.minDimension*.045f))
        }
        // Leaf cradle below the microbial planet.
        rotate(-24f, androidx.compose.ui.geometry.Offset(cx-r*.35f,cy+r*.55f)) {
            drawOval(Color(0xFF9FCB79), topLeft=androidx.compose.ui.geometry.Offset(cx-r*1.05f,cy+r*.34f),
                size=androidx.compose.ui.geometry.Size(r*1.05f,r*.34f))
        }
        rotate(24f, androidx.compose.ui.geometry.Offset(cx+r*.35f,cy+r*.55f)) {
            drawOval(Color(0xFFB8D99A), topLeft=androidx.compose.ui.geometry.Offset(cx+r*.02f,cy+r*.34f),
                size=androidx.compose.ui.geometry.Size(r*1.05f,r*.34f))
        }
        listOf(
            androidx.compose.ui.geometry.Offset(cx-size.width*.34f,cy-size.height*.30f),
            androidx.compose.ui.geometry.Offset(cx+size.width*.37f,cy-size.height*.20f),
            androidx.compose.ui.geometry.Offset(cx+size.width*.10f,cy-size.height*.43f)
        ).forEach { drawCircle(Color(0xFFE6D78B), size.minDimension*.035f, it) }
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
                        Box(Modifier.size(42.dp).background(Sage, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) { Text(when (m.group) { "Bacteria" -> "◉"; "Archaea" -> "✺"; "Fungi" -> "⌁"; "Microalgae" -> "✳"; "Protozoa" -> "◌"; else -> "✧" }, color = Forest, fontSize = 23.sp, fontWeight = FontWeight.Bold) }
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
        Column(Modifier.verticalScroll(rememberScrollState()).padding(horizontal = 20.dp).padding(bottom = 24.dp)) {
            ReferenceImageCard(m.name + " microscopy micrograph", "REFERENCE MICROGRAPH · ${m.name}", 190.dp)
            Text(m.group.uppercase(), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 10.sp, modifier = Modifier.padding(top = 15.dp))
            Text(m.name, color = MaterialTheme.colorScheme.onBackground, fontWeight = FontWeight.Bold, fontSize = 27.sp)
            Text(m.type, color = MaterialTheme.colorScheme.onBackground.copy(alpha = .7f))
            Text("OVERVIEW", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 18.dp))
            Text(m.summary, color = MaterialTheme.colorScheme.onBackground, lineHeight = 21.sp)
            profileSections(m).forEach { (heading, body) ->
                Text(heading, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.padding(top = 18.dp))
                Text(body, color = MaterialTheme.colorScheme.onBackground, fontSize = 13.sp, lineHeight = 19.sp, modifier = Modifier.padding(top = 4.dp))
            }
            Text("SCIENTIFIC RESOURCES", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.padding(top = 20.dp))
            OutlinedButton(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.ncbi.nlm.nih.gov/datasets/?taxon=" + URLEncoder.encode(m.name, "UTF-8")))) }, modifier = Modifier.fillMaxWidth()) { Text("Find genome records · NCBI Datasets") }
            OutlinedButton(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://pubmed.ncbi.nlm.nih.gov/?term=" + URLEncoder.encode(m.name, "UTF-8")))) }, modifier = Modifier.fillMaxWidth()) { Text("Find research papers · PubMed") }
            OutlinedButton(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://osdr.nasa.gov/"))) }, modifier = Modifier.fillMaxWidth()) { Text("NASA Open Science Data Repository") }
            Text("DATA STATUS", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 18.dp))
            Text("Educational organism profile. External database links open live search results. Quantitative growth and viability values are shown only when a traceable, strain-matched dataset is available.", color = MaterialTheme.colorScheme.onBackground, fontSize = 12.sp, lineHeight = 18.sp)
        }
    }
}


private data class ExtremeSite(val name: String, val region: String, val profile: String, val temp: Float, val ph: Float, val salinity: Float, val radiation: Float)
private val extremeSites = listOf(
    ExtremeSite("McMurdo Dry Valleys", "Antarctica", "Cold, dry, nutrient-poor polar desert", -10f, 7f, 1f, 35f),
    ExtremeSite("Dallol", "Ethiopia", "Geothermal, acidic and hypersaline pools; habitability is highly contested", 45f, 1f, 25f, 15f),
    ExtremeSite("Atacama Desert", "Chile", "Hyper-arid desert, high UV exposure and low nutrients", 28f, 7f, 4f, 65f),
    ExtremeSite("Yellowstone hot springs", "United States", "Geothermal systems with strong temperature and pH gradients", 70f, 6f, 1f, 10f),
    ExtremeSite("Rio Tinto", "Spain", "Acidic, iron-rich river with elevated dissolved metals", 22f, 2.5f, 2f, 10f),
    ExtremeSite("Mono Lake", "United States", "Alkaline, hypersaline lake", 20f, 10f, 8f, 10f),
    ExtremeSite("Lake Natron", "Tanzania", "Alkaline and saline lake with seasonal variation", 30f, 10f, 8f, 15f),
    ExtremeSite("Mariana Trench", "Pacific Ocean", "Deep-ocean pressure, darkness and low temperature", 2f, 7.5f, 3.5f, 5f),
    ExtremeSite("East Pacific Rise vents", "Pacific Ocean", "Hydrothermal vent gradients and chemical energy", 40f, 5f, 3.5f, 5f),
    ExtremeSite("Lut Desert", "Iran", "Hyper-arid desert with extreme surface heating", 45f, 7f, 1f, 60f),
    ExtremeSite("Chornobyl Exclusion Zone", "Ukraine", "Patchy, site-specific legacy radionuclide contamination", 15f, 6.5f, 1f, 25f),
    ExtremeSite("Bonneville Salt Flats", "United States", "Seasonally variable salt crusts and hypersaline brines", 25f, 7f, 20f, 15f)
)



@Composable
private fun ScenarioOutcomeCard(
    organism: Microbe, temp: Float, ph: Float, salinity: Float, radiation: Float,
    pressure: Float, gravity: Float, water: Float, light: Float
) {
    val idealTemp = when {
        organism.name.contains("Thermus") || organism.name.contains("Sulfolobus") -> 70f
        organism.name.contains("Halobacterium") -> 37f
        organism.name.contains("Methanocaldococcus") -> 80f
        organism.group == "Fungi" -> 28f
        organism.group == "Microalgae" || organism.name.contains("Anabaena") || organism.name.contains("Nostoc") -> 25f
        else -> 30f
    }
    val idealPh = when {
        organism.name.contains("Sulfolobus") -> 3f
        organism.name.contains("Dunaliella") -> 8f
        else -> 7f
    }
    val tempFit = (100f - kotlin.math.abs(temp - idealTemp) * 2.2f).coerceIn(0f, 100f)
    val phFit = (100f - kotlin.math.abs(ph - idealPh) * 13f).coerceIn(0f, 100f)
    val saltFit = when {
        organism.name.contains("Halobacterium") -> (salinity / 20f * 100f).coerceIn(0f, 100f)
        organism.name.contains("Dunaliella") -> (100f - kotlin.math.abs(salinity - 10f) * 7f).coerceIn(0f, 100f)
        else -> (100f - salinity * 4f).coerceIn(0f, 100f)
    }
    val stressPenalty = if (radiation > 50f) {
        if (organism.name.contains("Deinococcus")) 8f else 28f
    } else 0f
    val score = ((tempFit * .38f + phFit * .32f + saltFit * .18f + (100f - stressPenalty) * .12f)
        - if (pressure < 5f && organism.name != "Deinococcus radiodurans") 18f else 0f
        - if (water < 10f) 22f else 0f
        - if (organism.group == "Microalgae" && light < 15f) 15f else 0f).coerceIn(0f, 100f)
    val level = when {
        score >= 75f -> "Higher condition compatibility"
        score >= 45f -> "Moderate condition compatibility"
        else -> "Lower condition compatibility"
    }
    Card(Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 12.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFE9EFE5)), shape = RoundedCornerShape(20.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text("SCENARIO OUTCOME", color = Forest, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
            Text(level, color = Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 4.dp))
            Text("Educational compatibility index · ${score.toInt()}/100", color = Forest, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Canvas(Modifier.fillMaxWidth().height(24.dp).padding(vertical = 7.dp)) {
                drawRoundRect(Color(0xFFD0DCCF), cornerRadius = androidx.compose.ui.geometry.CornerRadius(10f))
                drawRoundRect(Forest, size = androidx.compose.ui.geometry.Size(size.width * score / 100f, size.height), cornerRadius = androidx.compose.ui.geometry.CornerRadius(10f))
            }
            Text("The selected settings are closer to or further from broad reference conditions for this organism. This is a rule-based teaching indicator, not a measured growth rate, viability percentage or validated biological prediction.", color = Ink, fontSize = 11.sp, lineHeight = 16.sp)
            Text("For quantitative prediction, connect a strain-matched dataset with time points, replicates and validation. The published isolate I9 dataset remains separate because its strain is not identified as this catalogue organism.", color = Ink.copy(alpha = .8f), fontSize = 10.sp, lineHeight = 15.sp, modifier = Modifier.padding(top = 7.dp))
        }
    }
}

@Composable
private fun LabsHubScreen(mod: Modifier, mode: String, setMode: (String) -> Unit, env: String, setEnv: (String) -> Unit, organism: Microbe, setOrganism: (Microbe) -> Unit) {
    var temp by remember { mutableFloatStateOf(25f) }
    var ph by remember { mutableFloatStateOf(7f) }
    var salinity by remember { mutableFloatStateOf(1f) }
    var radiation by remember { mutableFloatStateOf(20f) }
    var pressure by remember { mutableFloatStateOf(101f) }
    var gravity by remember { mutableFloatStateOf(1f) }
    var water by remember { mutableFloatStateOf(50f) }
    var light by remember { mutableFloatStateOf(50f) }
    var organismMenu by remember { mutableStateOf(false) }
    val space = mode == "Space"
    val earth = mode == "Earth"
    val compare = mode == "Compare"
    Column(mod.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 17.dp)) {
        Heading("Interactive workspace", "Simulation lab")
        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            listOf("Growth", "Space", "Earth", "Compare").forEach { item ->
                FilterChip(selected = mode == item, onClick = { setMode(item) }, label = { Text(item) })
            }
        }
        if (space || earth) {
            Text(if (space) "MISSION ENVIRONMENT" else "EARTH EXTREMES COLLECTION", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp, modifier = Modifier.padding(top = 16.dp, bottom = 7.dp))
            if (space) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("ISS", "Moon", "Mars").forEach { item ->
                        FilterChip(selected = env == item, onClick = {
                            setEnv(item)
                            when(item) {
                                "ISS" -> { temp = 22f; gravity = .01f; pressure = 101f; radiation = 20f; water = 50f }
                                "Moon" -> { temp = -20f; gravity = .16f; pressure = 0f; radiation = 80f; water = 1f }
                                else -> { temp = -30f; gravity = .38f; pressure = .6f; radiation = 65f; water = 5f }
                            }
                        }, label = { Text(item) })
                    }
                }
            } else {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp), contentPadding = PaddingValues(bottom = 5.dp)) {
                    items(extremeSites) { site ->
                        FilterChip(selected = env == site.name, onClick = {
                            setEnv(site.name); temp = site.temp; ph = site.ph; salinity = site.salinity; radiation = site.radiation
                        }, label = { Text(site.name) })
                    }
                }
            }
            EnvironmentScene(env, space)
            Text(if (space) when(env) { "ISS" -> "Orbital laboratory · microgravity scenario"; "Moon" -> "Lunar surface · reduced gravity scenario"; else -> "Martian surface · reduced pressure scenario" } else extremeSites.firstOrNull { it.name == env }?.let { it.region + " · " + it.profile } ?: "Select a field site", fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = .7f), modifier = Modifier.padding(top = 5.dp))
        }
        if (compare) {
            ComparisonWorkspace(env)
        } else {
            Card(Modifier.fillMaxWidth().padding(top = 14.dp), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.padding(17.dp)) {
                    Text("ORGANISM IN FOCUS", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.1.sp)
                    Box {
                        TextButton(onClick = { organismMenu = true }, contentPadding = PaddingValues(0.dp)) { Text(organism.name, fontWeight = FontWeight.Bold, fontSize = 18.sp); Icon(Icons.Default.ArrowDropDown, null) }
                        DropdownMenu(expanded = organismMenu, onDismissRequest = { organismMenu = false }) {
                            microbes.forEach { candidate -> DropdownMenuItem(text = { Text(candidate.name) }, onClick = { setOrganism(candidate); organismMenu = false }) }
                        }
                    }
                    Text("Shared organism selector across Growth, Space and Earth labs", fontSize = 10.sp, color = Muted)
                    HorizontalDivider(Modifier.padding(vertical = 12.dp))
                    Text(if (space || earth) "ENVIRONMENTAL PARAMETERS" else "CULTURE CONDITIONS", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Text("Temperature · ${temp.toInt()} °C", fontWeight = FontWeight.SemiBold)
                    Slider(value = temp, onValueChange = { temp = it }, valueRange = if (space) -100f..50f else if (earth) -20f..120f else 0f..50f)
                    Text("pH · ${"%.1f".format(ph)}", fontWeight = FontWeight.SemiBold)
                    Slider(value = ph, onValueChange = { ph = it }, valueRange = 0f..14f)
                    Text("Salinity · ${"%.1f".format(salinity)} PSU (scenario)", fontWeight = FontWeight.SemiBold)
                    Slider(value = salinity, onValueChange = { salinity = it }, valueRange = 0f..30f)
                    if (space || earth) {
                        Text("Radiation · ${radiation.toInt()} relative scenario units", fontWeight = FontWeight.SemiBold)
                        Slider(value = radiation, onValueChange = { radiation = it }, valueRange = 0f..100f)
                        Text("Pressure · ${"%.1f".format(pressure)} kPa (scenario)", fontWeight = FontWeight.SemiBold)
                        Slider(value = pressure, onValueChange = { pressure = it }, valueRange = 0f..110f)
                        Text("Gravity · ${"%.2f".format(gravity)} g", fontWeight = FontWeight.SemiBold)
                        Slider(value = gravity, onValueChange = { gravity = it }, valueRange = 0f..1f)
                        Text("Available water · ${water.toInt()}% (scenario)", fontWeight = FontWeight.SemiBold)
                        Slider(value = water, onValueChange = { water = it }, valueRange = 0f..100f)
                    } else {
                        Text("Light intensity · ${light.toInt()}% (scenario)", fontWeight = FontWeight.SemiBold)
                        Slider(value = light, onValueChange = { light = it }, valueRange = 0f..100f)
                    }
                    Text("Reset conditions", color = MaterialTheme.colorScheme.primary, modifier = Modifier.align(Alignment.End).clickable { temp = 25f; ph = 7f; salinity = 1f; radiation = 20f; pressure = 101f; gravity = 1f; water = 50f; light = 50f }.padding(8.dp), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
            if (!space && !earth && !compare) { PublishedGrowthDatasetCard() }
            ScenarioOutcomeCard(organism, temp, ph, salinity, radiation, pressure, gravity, water, light)
            Card(Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 24.dp), colors = CardDefaults.cardColors(containerColor = Sage), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Text("SCIENTIFIC STATUS", color = Forest, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                    Text("Scenario configured", color = Ink, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("Site presets are illustrative starting points, not live measurements. Experimental observations and AI predictions must be labelled separately. This build does not yet calculate validated growth or survival forecasts.", color = Ink, fontSize = 11.sp, lineHeight = 17.sp, modifier = Modifier.padding(top = 6.dp))
                }
            }
        }
    }
}

@Composable
private fun EnvironmentScene(environment: String, space: Boolean) {
    val target = when {
        environment == "ISS" -> Color(0xFF173B57)
        environment == "Moon" -> Color(0xFF444A58)
        environment == "Mars" -> Color(0xFF8B4938)
        environment.contains("Chornobyl") -> Color(0xFF405342)
        environment.contains("McMurdo") -> Color(0xFF668A9B)
        environment.contains("Dallol") -> Color(0xFFB86C32)
        environment.contains("Atacama") || environment.contains("Lut") -> Color(0xFFB77B3D)
        environment.contains("Yellowstone") || environment.contains("East Pacific") -> Color(0xFF9B633C)
        environment.contains("Rio Tinto") -> Color(0xFF8E4540)
        environment.contains("Mono Lake") || environment.contains("Natron") || environment.contains("Bonneville") -> Color(0xFF668C87)
        else -> Color(0xFF355E68)
    }
    val page = when (environment) {
        "ISS" -> "International Space Station"
        "Moon" -> "Moon"
        "Mars" -> "Mars"
        "Yellowstone hot springs" -> "Yellowstone National Park"
        "East Pacific Rise vents" -> "East Pacific Rise"
        "Lut Desert" -> "Dasht-e Lut"
        "Chornobyl Exclusion Zone" -> "Chernobyl Exclusion Zone"
        else -> environment
    }
    var photoBitmap by remember(environment) { mutableStateOf<androidx.compose.ui.graphics.ImageBitmap?>(null) }
    LaunchedEffect(page) {
        val query = when (environment) {
            "ISS" -> "International Space Station exterior Earth photograph"
            "Moon" -> "Moon lunar surface NASA landscape photograph"
            "Mars" -> "Mars surface landscape NASA rover photograph"
            "Chornobyl Exclusion Zone" -> "Chernobyl exclusion zone Pripyat landscape photograph"
            "McMurdo Dry Valleys" -> "McMurdo Dry Valleys Antarctica landscape"
            "Dallol" -> "Dallol Ethiopia hydrothermal landscape"
            "Atacama Desert" -> "Atacama Desert Chile landscape"
            "Yellowstone hot springs" -> "Yellowstone Grand Prismatic Spring landscape"
            "Rio Tinto" -> "Rio Tinto Spain red river landscape"
            "Mono Lake" -> "Mono Lake tufa California landscape"
            "Lake Natron" -> "Lake Natron Tanzania landscape"
            "Mariana Trench" -> "Mariana Trench deep sea underwater"
            "East Pacific Rise vents" -> "East Pacific Rise hydrothermal vent"
            "Lut Desert" -> "Dasht e Lut Iran desert landscape"
            "Bonneville Salt Flats" -> "Bonneville Salt Flats Utah landscape"
            else -> page + " landscape photograph"
        }
        photoBitmap = loadCommonsImage(query)
    }
    val scene by animateColorAsState(targetValue = target, animationSpec = tween(850), label = "scene")
    val shade by animateColorAsState(targetValue = if (space) Color(0xFF142A3B) else Color(0xFF203A32), animationSpec = tween(850), label = "shade")
    Box(Modifier.fillMaxWidth().height(164.dp).background(Brush.linearGradient(listOf(scene, shade)), RoundedCornerShape(20.dp))) {
        if (photoBitmap != null) {
            Image(
                bitmap = photoBitmap!!,
                contentDescription = "Reference photograph of $page",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                alpha = 0.78f
            )
        } else {
            Canvas(Modifier.fillMaxSize()) {
                for (i in 0..22) {
                    val x = size.width * ((i * 37 % 97) / 100f)
                    val y = size.height * ((i * 23 % 89) / 100f)
                    drawCircle(Color.White.copy(alpha = if (i % 3 == 0) .22f else .09f), radius = if (i % 4 == 0) 3.5f else 1.8f, center = androidx.compose.ui.geometry.Offset(x, y))
                }
                drawCircle(Color.White.copy(alpha = .12f), radius = size.height * .38f, center = androidx.compose.ui.geometry.Offset(size.width * .82f, size.height * .35f), style = Stroke(width = 2.dp.toPx()))
            }
        }
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Black.copy(alpha = .04f), Color.Black.copy(alpha = .72f)))))
        Column(Modifier.align(Alignment.BottomStart).padding(15.dp)) {
            Text(if (space) "MISSION VIEW" else "FIELD ENVIRONMENT", color = Color.White.copy(alpha = .82f), fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
            Text(environment, color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text(if (photoBitmap != null) "Reference image · Wikimedia Commons" else "Illustrative scene · image unavailable offline", color = Color.White.copy(alpha = .88f), fontSize = 10.sp)
        }
    }
}

@Composable
private fun ComparisonWorkspace(environment: String) {
    var first by remember { mutableStateOf(microbes[3]) }
    var second by remember { mutableStateOf(microbes[0]) }
    var firstMenu by remember { mutableStateOf(false) }
    var secondMenu by remember { mutableStateOf(false) }
    var compared by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxWidth().padding(top = 14.dp, bottom = 20.dp)) {
        Text("COMPARATIVE STUDY", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.3.sp)
        Text("Compare two microorganisms", fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Text("Compare both organisms under the same scenario: $environment. Select two profiles.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = .7f), modifier = Modifier.padding(top = 4.dp, bottom = 12.dp))
        Card(shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(15.dp)) {
                Text("ORGANISM A", fontSize = 9.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Box {
                    OutlinedButton(onClick = { firstMenu = true }, modifier = Modifier.fillMaxWidth()) { Text(first.name, modifier = Modifier.weight(1f)); Icon(Icons.Default.ArrowDropDown, null) }
                    DropdownMenu(expanded = firstMenu, onDismissRequest = { firstMenu = false }) { microbes.forEach { m -> DropdownMenuItem(text = { Text(m.name) }, onClick = { first = m; firstMenu = false; compared = false }) } }
                }
                Text("ORGANISM B", fontSize = 9.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 10.dp))
                Box {
                    OutlinedButton(onClick = { secondMenu = true }, modifier = Modifier.fillMaxWidth()) { Text(second.name, modifier = Modifier.weight(1f)); Icon(Icons.Default.ArrowDropDown, null) }
                    DropdownMenu(expanded = secondMenu, onDismissRequest = { secondMenu = false }) { microbes.forEach { m -> DropdownMenuItem(text = { Text(m.name) }, onClick = { second = m; secondMenu = false; compared = false }) } }
                }
                Button(onClick = { compared = true }, enabled = first.name != second.name, modifier = Modifier.fillMaxWidth().padding(top = 12.dp)) { Icon(Icons.Default.CompareArrows, null); Text("Compare profiles", modifier = Modifier.padding(start = 7.dp)) }
            }
        }
        if (compared) {
            Card(Modifier.fillMaxWidth().padding(top = 12.dp), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(15.dp)) {
                    Text("SIDE-BY-SIDE PROFILE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Row(Modifier.fillMaxWidth().padding(top = 9.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Column(Modifier.weight(1f)) { Text(first.name, fontWeight = FontWeight.Bold); Text(first.group + " · " + first.type, fontSize = 10.sp, color = Muted); Text(first.summary, fontSize = 11.sp, modifier = Modifier.padding(top = 6.dp)) }
                        VerticalDivider()
                        Column(Modifier.weight(1f)) { Text(second.name, fontWeight = FontWeight.Bold); Text(second.group + " · " + second.type, fontSize = 10.sp, color = Muted); Text(second.summary, fontSize = 11.sp, modifier = Modifier.padding(top = 6.dp)) }
                    }
                    Text("This is a catalogue-level comparison only. Quantitative growth or survival comparisons require organism-specific experimental datasets or validated predictive models.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .7f), modifier = Modifier.padding(top = 12.dp))
                }
            }
        }
    }
}

@Composable
private fun LabsScreen(mod: Modifier, mode: String, setMode: (String) -> Unit, env: String, setEnv: (String) -> Unit, temp: Float, setTemp: (Float) -> Unit, ph: Float, setPh: (Float) -> Unit, organism: Microbe, setOrganism: (Microbe) -> Unit) {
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

private data class GrowthReplicate(val condition: String, val temperature: Int, val salinity: Int, val values: List<Float>)

private val publishedGrowthReplicates = listOf(
    GrowthReplicate("Control", 20, 0, listOf(0.002877277f, 0.002821736f, 0.002628731f)),
    GrowthReplicate("Heat", 38, 0, listOf(0.006948503f, 0.006463301f, 0.006027596f)),
    GrowthReplicate("Salinity", 20, 20, listOf(0.001641926f, 0.001844834f, 0.001883032f)),
    GrowthReplicate("Heat + salinity", 38, 20, listOf(0.004810759f, 0.004926438f, 0.004205224f))
)

@Composable
private fun PublishedGrowthDatasetCard() {
    val means = publishedGrowthReplicates.map { it.values.average().toFloat() }
    val maxValue = 0.008f
    val context = LocalContext.current
    Card(Modifier.fillMaxWidth().padding(top = 14.dp), shape = RoundedCornerShape(20.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text("PUBLISHED EXPERIMENTAL DATA", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.1.sp)
            Text("Growth-rate response · isolate I9", fontSize = 19.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 4.dp))
            Text("Measured growth-rate estimates from three replicates per condition. The source reports isolate codes; I9 is not mapped to a catalogue species in this app.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .7f), lineHeight = 16.sp, modifier = Modifier.padding(top = 5.dp))
            Canvas(Modifier.fillMaxWidth().height(154.dp).padding(top = 10.dp)) {
                val left = 12f
                val right = size.width - 12f
                val top = 8f
                val bottom = size.height - 10f
                drawLine(Color(0xFF9AA99C), androidx.compose.ui.geometry.Offset(left, bottom), androidx.compose.ui.geometry.Offset(right, bottom), 2f)
                drawLine(Color(0xFF9AA99C), androidx.compose.ui.geometry.Offset(left, top), androidx.compose.ui.geometry.Offset(left, bottom), 2f)
                val step = (right - left) / means.size
                means.forEachIndexed { index, value ->
                    val barWidth = step * 0.48f
                    val x = left + step * index + (step - barWidth) / 2f
                    val y = bottom - (value / maxValue).coerceIn(0f, 1f) * (bottom - top)
                    drawRect(Color(0xFF4F9467), androidx.compose.ui.geometry.Offset(x, y), androidx.compose.ui.geometry.Size(barWidth, bottom - y))
                    drawCircle(Color(0xFF244F3A), radius = 4f, center = androidx.compose.ui.geometry.Offset(x + barWidth / 2f, y))
                }
            }
            publishedGrowthReplicates.forEachIndexed { index, sample ->
                Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(sample.condition, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        Text(sample.temperature.toString() + " °C · " + sample.salinity.toString() + " PSU · n=3", fontSize = 10.sp, color = Muted)
                    }
                    Text("%.6f".format(means[index]), fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                }
                if (index < publishedGrowthReplicates.lastIndex) HorizontalDivider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = .08f))
            }
            Text("Bars show mean reported growth-rate estimates. This dataset does not provide a viability percentage or a time-resolved growth curve.", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .7f), lineHeight = 15.sp, modifier = Modifier.padding(top = 8.dp))
            OutlinedButton(onClick = {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://zenodo.org/records/14285702")))
            }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
                Icon(Icons.Default.OpenInNew, null)
                Text("Open original Zenodo dataset", modifier = Modifier.padding(start = 7.dp))
            }
        }
    }
    Card(Modifier.fillMaxWidth().padding(top = 10.dp), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Sage)) {
        Column(Modifier.padding(15.dp)) {
            Text("VIABILITY DATA STATUS", color = Forest, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            Text("No viability percentage available in this dataset", color = Ink, fontSize = 15.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 4.dp))
            Text("Growth-rate estimates are not the same as live/dead counts or survival percentage. MICROVERSE leaves the viability graph unavailable until a traceable viability dataset is connected.", color = Ink, fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

@Composable
private fun ResearchScreen(mod: Modifier, note: String, setNote: (String) -> Unit) {
    val context = LocalContext.current
    Column(mod.fillMaxSize()) {
        Heading("Evidence, datasets and references", "Research desk")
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
                        Text("Notes are saved on this device and remain available after the app is closed.", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f), fontSize = 10.sp)
                    }
                }
            }
        }
    }
}
