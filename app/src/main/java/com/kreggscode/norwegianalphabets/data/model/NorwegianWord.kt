package com.kreggscode.norwegianalphabets.data.model

data class NorwegianWord(
    val norwegian: String,
    val english: String,
    val pronunciation: String,
    val category: String
)

object NorwegianWords {
    val commonWords = listOf(
        // Greetings
        NorwegianWord("Hei", "Hello", "hay", "Greetings"),
        NorwegianWord("God morgen", "Good morning", "goo mor-gen", "Greetings"),
        NorwegianWord("God dag", "Good day", "goo dahg", "Greetings"),
        NorwegianWord("God kveld", "Good evening", "goo kvell", "Greetings"),
        NorwegianWord("God natt", "Good night", "goo naht", "Greetings"),
        NorwegianWord("Ha det", "Goodbye", "hah deh", "Greetings"),
        NorwegianWord("Takk", "Thank you", "tahk", "Greetings"),
        NorwegianWord("Vær så god", "You're welcome", "vair shaw goo", "Greetings"),
        
        // Family
        NorwegianWord("Familie", "Family", "fah-mee-lee-eh", "Family"),
        NorwegianWord("Mor", "Mother", "moor", "Family"),
        NorwegianWord("Far", "Father", "fahr", "Family"),
        NorwegianWord("Søster", "Sister", "surs-ter", "Family"),
        NorwegianWord("Bror", "Brother", "broor", "Family"),
        NorwegianWord("Barn", "Child", "bahrn", "Family"),
        NorwegianWord("Besteforeldre", "Grandparents", "bes-teh-for-el-dreh", "Family"),
        
        // Food
        NorwegianWord("Mat", "Food", "maht", "Food"),
        NorwegianWord("Brød", "Bread", "brur", "Food"),
        NorwegianWord("Ost", "Cheese", "oost", "Food"),
        NorwegianWord("Melk", "Milk", "melk", "Food"),
        NorwegianWord("Kaffe", "Coffee", "kah-feh", "Food"),
        NorwegianWord("Te", "Tea", "teh", "Food"),
        NorwegianWord("Vann", "Water", "vahn", "Food"),
        NorwegianWord("Fisk", "Fish", "fisk", "Food"),
        NorwegianWord("Kjøtt", "Meat", "hyurt", "Food"),
        
        // Nature
        NorwegianWord("Fjell", "Mountain", "fyell", "Nature"),
        NorwegianWord("Fjord", "Fjord", "fyoor", "Nature"),
        NorwegianWord("Skog", "Forest", "skoog", "Nature"),
        NorwegianWord("Hav", "Sea", "hahv", "Nature"),
        NorwegianWord("Elv", "River", "elv", "Nature"),
        NorwegianWord("Innsjø", "Lake", "in-shur", "Nature"),
        NorwegianWord("Sol", "Sun", "sool", "Nature"),
        NorwegianWord("Måne", "Moon", "maw-neh", "Nature"),
        NorwegianWord("Stjerne", "Star", "styair-neh", "Nature"),
        
        // Colors
        NorwegianWord("Rød", "Red", "rur", "Colors"),
        NorwegianWord("Blå", "Blue", "blaw", "Colors"),
        NorwegianWord("Grønn", "Green", "grunn", "Colors"),
        NorwegianWord("Gul", "Yellow", "gool", "Colors"),
        NorwegianWord("Hvit", "White", "veet", "Colors"),
        NorwegianWord("Svart", "Black", "svahrt", "Colors"),
        
        // Numbers
        NorwegianWord("En", "One", "ehn", "Numbers"),
        NorwegianWord("To", "Two", "too", "Numbers"),
        NorwegianWord("Tre", "Three", "treh", "Numbers"),
        NorwegianWord("Fire", "Four", "fee-reh", "Numbers"),
        NorwegianWord("Fem", "Five", "femm", "Numbers"),
        NorwegianWord("Seks", "Six", "seks", "Numbers"),
        NorwegianWord("Sju", "Seven", "shoo", "Numbers"),
        NorwegianWord("Åtte", "Eight", "aw-teh", "Numbers"),
        NorwegianWord("Ni", "Nine", "nee", "Numbers"),
        NorwegianWord("Ti", "Ten", "tee", "Numbers")
    )
}
