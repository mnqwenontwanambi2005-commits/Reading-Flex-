package com.example.data

import com.example.R
import com.example.data.model.MembershipPlan
import com.example.data.model.Story
import com.example.data.model.StoryCategory
import com.example.data.model.StoryChapter
import com.example.data.model.StoryTier

object StoryCatalog {

    val featuredHeroStory = Story(
        id = "beneath_the_acacia_fire",
        title = "Beneath the Acacia Fire",
        subtitle = "A Tale of Two Sisters & the Rainmakers",
        author = "Naledi Moyo",
        region = "Southern Africa",
        category = StoryCategory.FOLKLORE,
        tier = StoryTier.FREE,
        readMinutes = 14,
        rating = 4.9f,
        synopsis = "When the rains fail three harvests running, two estranged sisters must cross the ochre plains to bargain with the keeper of the ancient fire.",
        chapters = listOf(
            StoryChapter(
                number = 1,
                title = "The Dry Moon",
                paragraphs = listOf(
                    "By the third dry moon, even the oldest acacia trees began to whisper in a brittle tongue. Elders gathered along the ash ring before dusk, watching the horizon where thunderclouds used to gather like proud cattle.",
                    "Amara kept the copper bowl wrapped inside her mother's woven shawl. It had not held rain since the winter of the red comet, yet her younger sister Thandi insisted the rim grew warm whenever lightning flickered far beyond the hills.",
                    "\"We do not beg a storm,\" Thandi said softly, tying leather cords around her ankles as twilight turned the grass to hammered bronze. \"We remind the sky what it promised.\"",
                    "Across the valley, the lantern fire flickered once—gold against the deepening obsidian—and two shadows stepped onto the old trading road toward the whispering ridge."
                ),
            ),
            StoryChapter(
                number = 2,
                title = "The Salt-Carved Well",
                paragraphs = listOf(
                    "By midnight the plains smelled of warm iron and wild sage. Stars hung close enough to bruise, and every pebble clicked beneath their sandals like a pebble shaken inside a diviner's gourd.",
                    "At the foot of the basalt kopje they found the salt-carved well their grandmother had spoken of only during harvest songs. Its lip was dry, yet a ribbon of cool air curled upward from the dark shaft, carrying the unmistakable scent of damp clay.",
                    "Amara hesitated, remembering the quarrel that had kept the two of them silent for two long seasons. Thandi knelt first, placing her palm beside her sister's on the stone rim.",
                    "\"Alone, the bowl only echoes,\" Thandi whispered. \"Hold it with me.\" Together they lowered the copper vessel into the singing darkness."
                ),
            ),
            StoryChapter(
                number = 3,
                title = "Thunder on the Ridge",
                paragraphs = listOf(
                    "The keeper of the fire wore no crown—only a cloak stitched from red-earth ash and brass bells that chimed whenever the wind shifted north. He sat beside a single glowing acacia root that burned without smoke.",
                    "\"You come late,\" he said, smiling with eyes like polished river stone. \"Most ask the sky to forgive them before they learn to forgive each other.\"",
                    "Amara lifted the copper bowl, now trembling with three heavy drops of rain gathered from the well's breath. She poured the first drop onto the root, the second between her sister's palms, and let the third touch the parched dust at their feet.",
                    "Far above the acacias, a low drumbeat rolled across the dark clouds. Before dawn, the first gold-edged raindrop kissed the valley floor—and the village woke singing."
                ),
            ),
        ),
        coverRes = R.drawable.img_hero_savanna_stories,
        isFeatured = true,
    )

    val stories: List<Story> = listOf(
        Story(
            id = "throne_of_ember",
            title = "Throne of Ember",
            subtitle = "Book I of the Solar Spire Cycle",
            author = "Chidi Okafor",
            region = "West Africa",
            category = StoryCategory.AFROFUTURISM,
            tier = StoryTier.PREMIUM,
            readMinutes = 22,
            rating = 4.9f,
            synopsis = "In a luminous sky-city powered by ancestral brass turbines, an apprentice cartographer uncovers a forgotten star-map hidden beneath the royal crown.",
            chapters = listOf(
                StoryChapter(
                    number = 1,
                    title = "The Brass Crown",
                    paragraphs = listOf(
                        "Above the lagoon of New Benin, solar arches hummed like tuning forks tuned to the evening tide. No candle had burned in the upper wards for a century, yet every balcony glowed with amber light.",
                        "Teni pressed her palm against the bronze pedestal holding the Ceremonial Crown. Beneath its geometric etchings pulsed a faint rhythm—older than the sky-towers, older than the treaty that bound the seven guilds.",
                        "The archive had called the crown an ornament. Her instruments insisted it was a key.",
                        "Far across the constellation ring, the night market silenced its drums as a single beam of gold rose above the central spire."
                    ),
                ),
                StoryChapter(
                    number = 2,
                    title = "Cartographer of Constellations",
                    paragraphs = listOf(
                        "In the vaulted observatory above the weavers' bridge, brass astrolabes hovered smoothly on silent magnetic cradles. Teni spread her holographic chart across the slate table and overlaid the pulse pattern recorded from the crown.",
                        "The coordinates refused to land on any harbor or asteroid mine. Instead, they sketched a forgotten corridor of sunlight looping past the old equatorial beacons.",
                        "Her mentor, Master Balogun, stepped from the doorway clutching a sealed copper cylinder. \"I wondered which apprentice would finally hear the crown sing,\" he murmured. \"The Council locked that route away before you were born.\"",
                        "Outside, wind-skiffs darted past amber billboards like sparks leaving a blacksmith's hearth."
                    ),
                ),
                StoryChapter(
                    number = 3,
                    title = "Ignition Over the Lagoon",
                    paragraphs = listOf(
                        "Teni climbed the narrow helix stair to the crown gallery while the midnight bells chimed across seven districts. Below her, lanterns glowed on fishing skiffs that still navigated by Orion just as their ancestors had.",
                        "When she aligned her copper stylus with the innermost chevron of the crown, every sky-tower along the lagoon dimmed for half a heartbeat—then blazed bright amber in unison.",
                        "A golden dome unfurled silently above the harbor, revealing star-charts older than steel, pointing outward toward worlds waiting for African names.",
                        "\"Time to draw a bigger map,\" Teni whispered, smiling into the wind."
                    ),
                ),
            ),
            coverRes = R.drawable.img_cover_throne_of_ember,
            isFeatured = true,
            trendingRank = 1,
        ),
        Story(
            id = "river_of_drums",
            title = "The River of Drums",
            subtitle = "Nocturnes from the Niger Delta",
            author = "Abena Mensah",
            region = "West Africa",
            category = StoryCategory.FOLKLORE,
            tier = StoryTier.FREE,
            readMinutes = 16,
            rating = 4.8f,
            synopsis = "Every harvest moon, an old ferryman rows a lantern-lit canoe to collect stories people refuse to speak aloud in the daylight.",
            chapters = listOf(
                StoryChapter(
                    number = 1,
                    title = "The Lantern Ferry",
                    paragraphs = listOf(
                        "The river always kept its own calendar. It ignored the clocks on the market wall and measured time by the weight of mist settling over the mangrove roots.",
                        "Papa Kwame lit his brass lantern only after the fireflies answered from the eastern bank. His carved canoe carried no coin box—only an empty gourd and a patient ear.",
                        "\"A secret carried alone grows sharp enough to tear the basket,\" he told the young traveler shivering on the wooden jetty. \"Drop it in the lantern light before the tide turns.\"",
                        "Somewhere beyond the silver reflection of the moon, a talking drum beat twice—slow, ceremonial, and unmistakably close."
                    ),
                ),
                StoryChapter(
                    number = 2,
                    title = "Echoes in the Reeds",
                    paragraphs = listOf(
                        "As the paddle sliced clean rings into the obsidian water, the traveler finally spoke of a brother lost to the southern city, of a promise left folded inside a tin trunk.",
                        "Papa Kwame neither hurried nor judged. He lifted a hollowed calabash toward the misty reeds, and as the final word left the traveler's lips, the water shimmered softly with pale gold fireflies.",
                        "\"Every river carries two currents,\" the old man said gently. \"One moves the boats. The other moves the grief we refuse to bury.\""
                    ),
                ),
                StoryChapter(
                    number = 3,
                    title = "The Harvest Tide",
                    paragraphs = listOf(
                        "Before dawn spilled saffron across the palm fronds, the canoe glided back beneath the wooden market bridge. On the far shore, someone was already warming fresh plantains over charcoal embers.",
                        "The traveler stepped onto solid mud feeling inexplicably lighter, as though a brass padlock had finally opened somewhere inside his ribs.",
                        "Behind him, Papa Kwame lowered the lantern wick just a breath, waiting for the next harvest moon and the next unspoken song."
                    ),
                ),
            ),
            coverRes = R.drawable.img_cover_river_of_drums,
            isFeatured = true,
            trendingRank = 2,
        ),
        Story(
            id = "echoes_of_zimbabwe",
            title = "Echoes of Stone & Gold",
            subtitle = "Chronicle of the Highland Court",
            author = "Tendai Chikwava",
            region = "Southern Africa",
            category = StoryCategory.HISTORICAL,
            tier = StoryTier.PREMIUM,
            readMinutes = 26,
            rating = 4.9f,
            synopsis = "Set amid the soaring dry-stone towers of Great Zimbabwe, a royal mason races to finish the western chevron wall before rival traders arrive.",
            chapters = listOf(
                StoryChapter(
                    number = 1,
                    title = "Granite Without Mortar",
                    paragraphs = listOf(
                        "Morning fog clung tightly to the granite ramparts, softening centuries of chisel marks into rippling gold. Below the Great Enclosure, cattle bells chimed through rising cooking smoke.",
                        "Rudo traced the mortarless curve of stone with dust-whitened fingers. Every slab leaned inward by a hair's breadth—built not to fight the mountain wind, but to lean with it for a thousand seasons.",
                        "When the messenger arrived with news of caravans crossing the eastern pass, Rudo turned toward the carved soapstone bird overlooking the valley and smiled.",
                        "\"Let them come,\" he said. \"The walls will speak before we do.\""
                    ),
                ),
                StoryChapter(
                    number = 2,
                    title = "The Chevron Line",
                    paragraphs = listOf(
                        "At noon, heat rose from the sunlit granite blocks like invisible banners. Twenty apprentices carried wedges of quarried stone in steady rhythm, guided by songs handed down through four generations of builders.",
                        "An envoy from the coast arrived bearing porcelain bowls and bolts of indigo silk, squinting up in disbelief at the sheer rising cone of the tower.",
                        "\"How does a wall stand thirty feet high with no mud between its teeth?\" the envoy asked. Rudo handed him a wooden plumb line and tapped a single fitted slab that refused to shift by a grain of sand.",
                        "\"Because we listen to where each stone already wants to rest.\""
                    ),
                ),
                StoryChapter(
                    number = 3,
                    title = "Gold at Dusk",
                    paragraphs = listOf(
                        "When the final chevron stone clicked cleanly into the western parapet, the valley exhaled a shout that echoed off the granite hills like thunder.",
                        "Torchlight bloomed along the passageways as elders carried hammered gold ornaments and ivory flutes to dedicate the tower before nightfall.",
                        "Rudo dusted the pale grit from his hands and gazed across the kingdom stretching toward the warm horizon—a monument built to outlast empires, rumors, and time itself."
                    ),
                ),
            ),
            coverRes = R.drawable.img_cover_echoes_of_zimbabwe,
            isFeatured = true,
            trendingRank = 3,
        ),
        Story(
            id = "midnight_in_lagos",
            title = "Midnight Over Third Mainland",
            subtitle = "Voices of the Restless Lagoon",
            author = "Kemi Adeyemi",
            region = "West Africa",
            category = StoryCategory.URBAN,
            tier = StoryTier.FREE,
            readMinutes = 12,
            rating = 4.7f,
            synopsis = "A jazz trumpeter, an architect, and a late-night radio host cross paths during one unforgettable rainstorm across Lagos.",
            chapters = listOf(
                StoryChapter(
                    number = 1,
                    title = "Frequency 98.4",
                    paragraphs = listOf(
                        "At two in the morning, the lagoon traded its daytime roar for neon ribbons reflected in warm puddles. Traffic finally exhaled across the long spine of the bridge.",
                        "Inside the sixth-floor studio, Sade leaned closer to the microphone while vinyl crackled softly in her headphones. \"For everyone still awake chasing a tomorrow that hasn't replied yet—this one is yours.\"",
                        "Three blocks east, Dapo paused beneath the awning of a closed bookshop with his brass trumpet tucked under his coat, listening to the city answer back note for note."
                    ),
                ),
                StoryChapter(
                    number = 2,
                    title = "Coffee After Thunder",
                    paragraphs = listOf(
                        "When the tropical downpour turned the gutters into silver streams, all three strangers ended up under the striped canopy of Mama Titi's all-night kiosk sharing sweet ginger tea.",
                        "Chuka unrolled damp blueprints onto a plastic crate—dreaming aloud of shaded bamboo courtyards that cooled the island without roaring generators.",
                        "Dapo answered with a quiet brass riff that made even the exhausted night guard tap his heels against the pavement."
                    ),
                ),
                StoryChapter(
                    number = 3,
                    title = "First Ferry East",
                    paragraphs = listOf(
                        "By five, the storm broke into soft apricot clouds floating above Victoria Island. Sade sketched the melody on the back of a studio cue card and slipped her card across the table.",
                        "\"Next Friday,\" she grinned. \"Bring the horn and bring the blueprints. Lagos deserves a soundtrack that remembers how to dream.\""
                    ),
                ),
            ),
            coverMotifIndex = 0,
            trendingRank = 4,
        ),
        Story(
            id = "saffron_and_salt",
            title = "Saffron, Salt & Sea Breeze",
            subtitle = "Letters from Stone Town",
            author = "Amina Hassan",
            region = "East Africa",
            category = StoryCategory.ROMANCE,
            tier = StoryTier.FREE,
            readMinutes = 15,
            rating = 4.8f,
            synopsis = "Two rival spice merchants inherit neighboring courtyards in Zanzibar—and discover a decades-old bundle of unfinished love letters.",
            chapters = listOf(
                StoryChapter(
                    number = 1,
                    title = "The Mahogany Door",
                    paragraphs = listOf(
                        "The carved mahogany door between their courtyards had stayed bolted for twenty monsoons, though the scent of roasted cardamom drifted right through the keyhole every Friday morning.",
                        "Farida unfolded the yellowed ribbon-bound page with careful hands. The ink had faded from black to warm walnut, yet the handwriting carried unmistakable urgency.",
                        "\"Meet me where the dhows tilt east,\" it read, \"before the salt steals the rest of our summer.\""
                    ),
                ),
                StoryChapter(
                    number = 2,
                    title = "Cloves & Reconciliation",
                    paragraphs = listOf(
                        "From the opposite side of the coral wall came the clink of brass scales. Tariq had found the matching half of the bundle tucked inside his grandfather's cedar ledger.",
                        "Over two small cups of spiced coffee perched on the sunlit stairwell, their stubborn rivalry dissolved into laughter as they pieced together the stubborn romance their grandparents had never dared finish."
                    ),
                ),
                StoryChapter(
                    number = 3,
                    title = "Where the Dhows Tilt East",
                    paragraphs = listOf(
                        "That evening, white triangular sails leaned gracefully into the Indian Ocean breeze while the sky blazed turmeric gold.",
                        "For the first time in twenty years, the heavy brass bolt slid open—and a single sprig of jasmine lay waiting across the threshold."
                    ),
                ),
            ),
            coverMotifIndex = 1,
        ),
        Story(
            id = "shadow_of_the_rift",
            title = "The Glass Ledger of Nairobi",
            subtitle = "An Inspector Kamau Mystery",
            author = "David Mwangi",
            region = "East Africa",
            category = StoryCategory.MYSTERY,
            tier = StoryTier.PREMIUM,
            readMinutes = 19,
            rating = 4.8f,
            synopsis = "When an heirloom manuscript vanishes from a private gallery on the eve of auction, every collector in Westlands has an airtight alibi.",
            chapters = listOf(
                StoryChapter(
                    number = 1,
                    title = "An Unbroken Seal",
                    paragraphs = listOf(
                        "Rain tapped a hurried rhythm against the conservatory glass. Inside, the brass display case sat gleaming, spotless, and utterly empty—its wax seal unbroken.",
                        "Inspector Kamau adjusted his glasses and ignored the frantic whispers echoing across the marble floor. \"Locks only stop honest people,\" he remarked, crouching beside the faint red-soil print near the plinth.",
                        "\"Tell me who took the shortcut through the garden before eight.\""
                    ),
                ),
                StoryChapter(
                    number = 2,
                    title = "The Red-Soil Clue",
                    paragraphs = listOf(
                        "Three guests swore they had never left the jazz quartet in the main hall. Yet only one pair of leather loafers bore the unmistakable iron-rich dust of the jacaranda walkway.",
                        "Kamau calmly flipped open the gallery's guestbook beside the lamp and traced an inked correction made precisely twenty minutes before the lights flickered."
                    ),
                ),
                StoryChapter(
                    number = 3,
                    title = "The Last Page",
                    paragraphs = listOf(
                        "The manuscript had never left the building at all. Concealed flat inside the false back of the auctioneer's lectern, it waited quietly for the crowd to scatter.",
                        "As dawn gilded the Nairobi skyline, Kamau handed the leather-bound treasure safely back to the curator—leaving only a cryptic smile and an unfinished cup of Kenyan chai."
                    ),
                ),
            ),
            coverMotifIndex = 2,
        ),
        Story(
            id = "queen_of_the_gold_coast",
            title = "Crown of the Golden Stool",
            subtitle = "A Saga of Ashanti Diplomacy",
            author = "Kwaku Boateng",
            region = "West Africa",
            category = StoryCategory.HISTORICAL,
            tier = StoryTier.FREE,
            readMinutes = 20,
            rating = 4.9f,
            synopsis = "A young linguist rises in the royal court, mastering proverbs and diplomacy to unite fractured trading houses before the dry season ends.",
            chapters = listOf(
                StoryChapter(
                    number = 1,
                    title = "Threads of Memory",
                    paragraphs = listOf(
                        "In the courtyard of the weavers, every thread held a memory. Gold silk was never merely bright; it was an argument, a greeting, or a promise depending on the fold.",
                        "Afua rehearsed her father's final lesson beneath the shade of the silk-cotton tree: \"A sharp proverb heals faster than a sharp blade, daughter. Choose your words as carefully as your sandals.\""
                    ),
                ),
                StoryChapter(
                    number = 2,
                    title = "The Speaking Staff",
                    paragraphs = listOf(
                        "When the rival chiefs arrived beneath ceremonial umbrellas of crimson and gold, silence stretched tighter than a drumhead across the palace square.",
                        "Stepping forward with the carved gilded staff resting lightly on her shoulder, Afua opened the assembly not with demands, but with a story every grandfather in the yard remembered."
                    ),
                ),
            ),
            coverMotifIndex = 3,
        ),
        Story(
            id = "velvet_dusk_cape",
            title = "Where the Table Clouds Rest",
            subtitle = "A Cape Town Drama",
            author = "Thabo Dlamini",
            region = "Southern Africa",
            category = StoryCategory.ROMANCE,
            tier = StoryTier.PREMIUM,
            readMinutes = 17,
            rating = 4.7f,
            synopsis = "After years abroad, a botanical illustrator returns to the Cape to save her grandmother's glasshouse and confront the promise she left behind.",
            chapters = listOf(
                StoryChapter(
                    number = 1,
                    title = "Protea in Amber",
                    paragraphs = listOf(
                        "By late afternoon, the tablecloth cloud spilled silently over the stone rim of the mountain, cooling the protea garden below. Inside the conservatory, pressed petals lay arranged like amber constellations across linen paper.",
                        "Lerato hadn't expected the kettle to already be humming—or for Sipho to be standing beside the doorway holding the very sketchbook she had abandoned seven autumns ago."
                    ),
                ),
                StoryChapter(
                    number = 2,
                    title = "Roots After Winter",
                    paragraphs = listOf(
                        "Between cracked glass panes and warm cedar shelves, they spent the evening sorting watercolor studies of wild fynbos while the Atlantic wind whistled politely outside.",
                        "Some promises, Lerato realized, never wither in the dark—they simply wait for the right rain to return."
                    ),
                ),
            ),
            coverMotifIndex = 4,
        ),
        Story(
            id = "clockwork_karoo",
            title = "Star-Runners of the Karoo",
            subtitle = "Orbital Tales of the High Plateau",
            author = "Zanele Khumalo",
            region = "Southern Africa",
            category = StoryCategory.AFROFUTURISM,
            tier = StoryTier.FREE,
            readMinutes = 18,
            rating = 4.8f,
            synopsis = "Beneath the clearest radio skies on Earth, a young engineer intercepts a repeating harmonic broadcast coming from deep beyond the Kuiper Belt.",
            chapters = listOf(
                StoryChapter(
                    number = 1,
                    title = "Seventy Dishes",
                    paragraphs = listOf(
                        "The desert dish array stood seventy strong against the ink-black sky, turning in silent choreography toward the southern cross.",
                        "Siphiwe widened the audio gain and blinked as the static snapped into a familiar three-note cadence—an old lullaby his grandmother hummed over charcoal braziers."
                    ),
                ),
                StoryChapter(
                    number = 2,
                    title = "Answer From the Dust",
                    paragraphs = listOf(
                        "Checking the spectrogram twice, his hands trembled with fierce wonder. The signal wasn't drifting randomly; it was echoing back his own calibration tone shifted softly into harmony.",
                        "Above the quiet Karoo scrubland, the Milky Way glowed like spilled gold—and Siphiwe reached calmly for the transmit key."
                    ),
                ),
            ),
            coverMotifIndex = 5,
        ),
    )

    val featuredStories: List<Story>
        get() = stories.filter { it.isFeatured }

    val trendingStories: List<Story>
        get() = stories.filter { it.trendingRank != null }.sortedBy { it.trendingRank }

    fun storyCountFor(category: StoryCategory): Int {
        val countInCatalog = stories.count { it.category == category }
        val heroExtra = if (featuredHeroStory.category == category) 1 else 0
        return countInCatalog + heroExtra
    }

    fun allReadableStories(): List<Story> = listOf(featuredHeroStory) + stories

    fun findStoryById(id: String?): Story? = allReadableStories().firstOrNull { it.id == id }

    val membershipPlans: List<MembershipPlan> = listOf(
        MembershipPlan(
            id = "free",
            name = "Reader",
            price = "Free",
            cadence = "Forever",
            badge = "CURRENT PLAN",
            isHighlighted = false,
            description = "Begin exploring original African stories across all six storytelling worlds.",
            features = listOf(
                "Unlimited access to Free stories across all 6 genres",
                "Adjustable reading typography, serif toggle & 3 paper modes",
                "Curated weekly Editor\u2019s Pick & live Flexy Mode chats",
                "Saved shelf bookmarks & automatic chapter resume",
            ),
        ),
        MembershipPlan(
            id = "premium",
            name = "Reading Flex Gold",
            price = "$4.99",
            cadence = "per month",
            badge = "MOST POPULAR",
            isHighlighted = true,
            description = "Unlock the complete anthology and support independent African writers directly.",
            features = listOf(
                "Everything in Reader, plus full Premium library",
                "Early access to serialized epics & novellas",
                "Priority Flexy Mode literary companion sessions",
                "Gold reader badge & curated author notes",
            ),
        ),
    )
}
