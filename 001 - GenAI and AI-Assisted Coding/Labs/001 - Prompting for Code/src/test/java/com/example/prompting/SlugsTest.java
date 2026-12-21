package com.example.prompting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SlugsTest {

    @Test
    void lowercasesAndJoinsWordsWithHyphens() {
        assertEquals("getting-started-with-java", Slugs.toSlug("Getting Started with Java"));
    }

    @Test
    void replacesPunctuationWithASingleHyphen() {
        assertEquals("java-and-sql-a-primer", Slugs.toSlug("Java & SQL: A Primer"));
    }

    @Test
    void keepsDigits() {
        assertEquals("top-10-tips-for-2026", Slugs.toSlug("Top 10 Tips for 2026"));
    }

    @Test
    void trimsHyphensFromTheEnds() {
        assertEquals("hello-world", Slugs.toSlug("  --Hello, World!--  "));
    }

    @Test
    void returnsEmptyStringForBlankInput() {
        assertEquals("", Slugs.toSlug("   "));
    }

    @Test
    void returnsEmptyStringForNull() {
        assertEquals("", Slugs.toSlug(null));
    }
}
