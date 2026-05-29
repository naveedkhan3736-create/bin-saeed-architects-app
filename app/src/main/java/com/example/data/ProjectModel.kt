package com.example.data

data class ProjectItem(
    val id: String,
    val title: String,
    val category: String, // "Residential", "Commercial", "3D Render"
    val subtitle: String,
    val location: String,
    val description: String,
    val area: String,
    val style: String,
    val keyMaterials: List<String>,
    val highlights: List<String>
)

// List of realistic luxury architectural projects from Bin Saeed Architects
val StaticProjectList = listOf(
    ProjectItem(
        id = "elite_ivory_villa",
        title = "Elite Ivory Villa",
        category = "Residential",
        subtitle = "Modern Double-Height Residential Block",
        location = "DHA, Karachi",
        description = "A magnificent minimalist modern villa that combines massive floor-to-ceiling glass screens with elegant cladding of ivory Travertine marble. Designed for ventilation, standard wind flow patterns, and privacy, this residence stands as an iconic landmark of high architectural beauty.",
        area = "1,000 Sq. Yards",
        style = "Minimalist Modernism",
        keyMaterials = listOf("Travertine Marble", "Champagne Brass Columns", "Tempered Low-E Glass", "Oak Flooring"),
        highlights = listOf("Double-height lounge glass screen", "Floating steel staircase", "Sunlit interior courtyard with water spout")
    ),
    ProjectItem(
        id = "golden_line_plaza",
        title = "Golden Line Plaza",
        category = "Commercial",
        subtitle = "Premium Corporate Plaza & Retail Centre",
        location = "Clifton, Karachi",
        description = "A sophisticated retail and office tower displaying an asymmetrical facade layout. The grid of structural bronze and champagne steel shields the glass from solar heat while creating an iconic visual rhythm modeled after modern corporate luxury.",
        area = "45,000 Sq. Ft.",
        style = "Modern Architectural Grid",
        keyMaterials = listOf("Golden Anodized Aluminum", "Insulated Curtain Glass", "Slate Stone Finishes"),
        highlights = listOf("Open-air terrace cafeteria", "Triple-height structural entry lobby", "Automated smart shade systems")
    ),
    ProjectItem(
        id = "the_oasis_residence",
        title = "The Oasis Residence",
        category = "Residential",
        subtitle = "Contemporary Luxury Estate",
        location = "Sector E-11, Islamabad",
        description = "Set against the backdrop of Margalla hills, this residence explores the seamless integration of indoor-outdoor transitions. A floating steel cantonment projects over a reflecting swimming pool pool line to create a truly transcendent residence.",
        area = "1,200 Sq. Yards",
        style = "Organic Contemporary",
        keyMaterials = listOf("Exposed White Concrete", "Teak Louvers", "Black Basalt Slate"),
        highlights = listOf("Panoramic sliding glass doors", "Cantilevered infinity pool deck", "Rooftop observation terrace")
    ),
    ProjectItem(
        id = "glass_pavilion_office",
        title = "The Glass Pavilion Office",
        category = "Commercial",
        subtitle = "Transparent Corporate Office Gateway",
        location = "Gulberg, Lahore",
        description = "An environment-friendly office pavilion using deep structural spans to optimize floor plan layout without columns. An integrated skylight shafts natural daylight deep into active workspaces to promote wellness and design aesthetics.",
        area = "15,000 Sq. Ft.",
        style = "High-Tech Structuralism",
        keyMaterials = listOf("Suspended Tension Glazing", "Raw Exposed Steel", "Micro-perforated Acoustical Panels"),
        highlights = listOf("Centred light funnel atrium", "Zero-column flexible layout plans", "Rooftop solar louvers")
    ),
    ProjectItem(
        id = "marble_harmony_lobby",
        title = "Marble Harmony Lobby",
        category = "3D Render",
        subtitle = "Immersive 3D Lobby Rendering",
        location = "Executive Terminal",
        description = "A conceptual design study visualizing high-end hotel lobby spaces. Heavy horizontal charcoal marble walls are balanced by soft bronze architectural lights and active internal light fountains, rendered with high design precision.",
        area = "3,500 Sq. Ft.",
        style = "Luxury Interior Rendering",
        keyMaterials = listOf("Nero Marquina Marble", "Brushed Gold Trims", "Acoustical Velvet Wall Panels"),
        highlights = listOf("Floating vertical helix staircase", "Recessed circular light coves", "Dynamic water display wall")
    ),
    ProjectItem(
        id = "minimalist_brass_bedroom",
        title = "Minimalist Brass Bedroom",
        category = "3D Render",
        subtitle = "3D Interior Concepts Study",
        location = "Executive Suite Design",
        description = "A luxury bedroom concept focusing on warm light leakage and physical materials interaction. Features a custom geometric headboard made of brushed brass trims, charcoal slate blocks, and dark walnut fluted louvers, generating a warm elegant sleep sanctuary.",
        area = "650 Sq. Ft.",
        style = "Warm Luxury Minimalism",
        keyMaterials = listOf("Fluted Walnut Panels", "Oxidized Brass Slabs", "Slate Accent Tiles"),
        highlights = listOf("Integrated custom linear LEDs", "Floating designer bedside cantilevers", "Walk-in structural dark dressing room")
    )
)
