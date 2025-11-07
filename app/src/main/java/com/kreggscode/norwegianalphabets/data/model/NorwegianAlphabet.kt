package com.kreggscode.norwegianalphabets.data.model

data class NorwegianAlphabet(
    val letter: String,
    val name: String,
    val pronunciation: String,
    val example: String,
    val exampleTranslation: String
)

object NorwegianAlphabets {
    val letters = listOf(
        NorwegianAlphabet("A", "a", "ah", "appelsin", "orange"),
        NorwegianAlphabet("B", "be", "beh", "bil", "car"),
        NorwegianAlphabet("C", "se", "seh", "curry", "curry"),
        NorwegianAlphabet("D", "de", "deh", "dag", "day"),
        NorwegianAlphabet("E", "e", "eh", "eple", "apple"),
        NorwegianAlphabet("F", "eff", "eff", "fisk", "fish"),
        NorwegianAlphabet("G", "ge", "geh", "glass", "glass"),
        NorwegianAlphabet("H", "hå", "haw", "hus", "house"),
        NorwegianAlphabet("I", "i", "ee", "is", "ice"),
        NorwegianAlphabet("J", "jod", "yod", "jul", "Christmas"),
        NorwegianAlphabet("K", "kå", "kaw", "katt", "cat"),
        NorwegianAlphabet("L", "ell", "ell", "lampe", "lamp"),
        NorwegianAlphabet("M", "emm", "emm", "mat", "food"),
        NorwegianAlphabet("N", "enn", "enn", "natt", "night"),
        NorwegianAlphabet("O", "o", "oh", "olje", "oil"),
        NorwegianAlphabet("P", "pe", "peh", "pære", "pear"),
        NorwegianAlphabet("Q", "ku", "koo", "quiz", "quiz"),
        NorwegianAlphabet("R", "ærr", "air", "rød", "red"),
        NorwegianAlphabet("S", "ess", "ess", "sol", "sun"),
        NorwegianAlphabet("T", "te", "teh", "tre", "tree"),
        NorwegianAlphabet("U", "u", "oo", "ull", "wool"),
        NorwegianAlphabet("V", "ve", "veh", "vann", "water"),
        NorwegianAlphabet("W", "dobbelt-ve", "dobbelt-veh", "wok", "wok"),
        NorwegianAlphabet("X", "eks", "eks", "xylofon", "xylophone"),
        NorwegianAlphabet("Y", "y", "ew", "yr", "drizzle"),
        NorwegianAlphabet("Z", "sett", "sett", "zebra", "zebra"),
        NorwegianAlphabet("Æ", "æ", "ay", "ære", "honor"),
        NorwegianAlphabet("Ø", "ø", "uh", "øl", "beer"),
        NorwegianAlphabet("Å", "å", "aw", "år", "year")
    )
}
