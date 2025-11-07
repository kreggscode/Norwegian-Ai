package com.kreggscode.norwegianalphabets.data.model

data class CultureItem(
    val title: String,
    val description: String,
    val category: String
)

object NorwegianCulture {
    val items = listOf(
        // History
        CultureItem(
            "Viking Age",
            "Norway's Viking Age (793-1066 AD) was a period of Norse expansion through trade, colonization, and raids. Vikings were skilled sailors who explored as far as North America, leaving a lasting impact on European history.",
            "History"
        ),
        CultureItem(
            "Independence Day",
            "May 17th (Syttende Mai) celebrates Norway's constitution of 1814. Norwegians celebrate with parades, traditional costumes (bunad), and festive gatherings throughout the country.",
            "History"
        ),
        CultureItem(
            "Sami People",
            "The indigenous Sami people have inhabited northern Norway for thousands of years. They maintain their unique language, culture, and traditional reindeer herding practices.",
            "History"
        ),
        
        // Cuisine
        CultureItem(
            "Brunost (Brown Cheese)",
            "A sweet, caramel-colored whey cheese that's uniquely Norwegian. Made from goat's milk, it has a distinctive sweet and tangy flavor and is often served on bread or waffles.",
            "Cuisine"
        ),
        CultureItem(
            "Lutefisk",
            "A traditional dish of dried whitefish (usually cod) treated with lye. Despite its pungent smell, it's a beloved Christmas tradition served with bacon, peas, and potatoes.",
            "Cuisine"
        ),
        CultureItem(
            "Rakfisk",
            "Fermented trout that's been salted and left to ferment for months. This delicacy is typically enjoyed during autumn and winter, served with flatbread and sour cream.",
            "Cuisine"
        ),
        CultureItem(
            "Kjøttkaker",
            "Traditional Norwegian meatballs made with beef or a beef-pork mixture, served with brown gravy, boiled potatoes, and lingonberry jam.",
            "Cuisine"
        ),
        CultureItem(
            "Lefse",
            "A traditional soft Norwegian flatbread made with potatoes, flour, butter, and milk. Often served with butter and sugar, or used to wrap hot dogs.",
            "Cuisine"
        ),
        
        // Traditions
        CultureItem(
            "Friluftsliv",
            "The Norwegian concept of 'open-air living' emphasizes spending time in nature. Hiking, skiing, and camping are integral parts of Norwegian culture and lifestyle.",
            "Traditions"
        ),
        CultureItem(
            "Bunad",
            "Traditional Norwegian folk costumes with distinct regional variations. Each area has its own unique design, embroidery, and accessories, worn on special occasions.",
            "Traditions"
        ),
        CultureItem(
            "Janteloven",
            "The 'Law of Jante' is an unwritten social code emphasizing humility and collective well-being over individual achievement. It reflects Norwegian values of equality and modesty.",
            "Traditions"
        ),
        CultureItem(
            "Kos (Koselig)",
            "The Norwegian concept of coziness and contentment. Similar to Danish 'hygge', it involves creating warm, intimate moments with friends, family, candles, and comfort.",
            "Traditions"
        ),
        
        // Nature
        CultureItem(
            "Fjords",
            "Norway's iconic fjords are deep, narrow inlets carved by glaciers. The Geirangerfjord and Nærøyfjord are UNESCO World Heritage sites, showcasing stunning natural beauty.",
            "Nature"
        ),
        CultureItem(
            "Northern Lights",
            "The Aurora Borealis is visible in northern Norway from September to April. This natural light display creates dancing curtains of green, pink, and purple across the night sky.",
            "Nature"
        ),
        CultureItem(
            "Midnight Sun",
            "In summer, northern Norway experiences 24-hour daylight. The sun never sets, creating unique opportunities for outdoor activities at any hour.",
            "Nature"
        ),
        
        // Modern Culture
        CultureItem(
            "Nobel Peace Prize",
            "The Nobel Peace Prize is awarded annually in Oslo, Norway. The Norwegian Nobel Committee selects laureates who have made significant contributions to peace.",
            "Modern"
        ),
        CultureItem(
            "Oil and Prosperity",
            "Discovery of North Sea oil in the 1960s transformed Norway into one of the world's wealthiest nations. The Government Pension Fund manages oil revenues for future generations.",
            "Modern"
        ),
        CultureItem(
            "Environmental Leadership",
            "Norway is a global leader in environmental protection and renewable energy. The country aims to be carbon-neutral by 2030 and leads in electric vehicle adoption.",
            "Modern"
        )
    )
}
