import Testing
import SysLocale

@Suite("SysLocale Swift Export Tests")
struct SysLocaleExportTests {
    @Test("getLocale returns non-empty BCP 47 tag without trailing NUL")
    func getLocaleReturnsValidTag() throws {
        let rawLocale = SysLocale.getLocale()
        let locale = try #require(rawLocale)
        #expect(!locale.isEmpty)
        #expect(!locale.hasSuffix("\0"))
    }

    @Test("getLocales iterates non-empty BCP 47 tags matching getLocale head")
    func getLocalesIteratesNonEmptyTags() throws {
        let rawPrimary = SysLocale.getLocale()
        let primary = try #require(rawPrimary)
        let locales = SysLocale.getLocales()
        #expect(locales.hasNext())
        let first = try #require(locales.next() as? String)
        #expect(first == primary)
        #expect(!first.isEmpty)
        #expect(!first.hasSuffix("\0"))
        var count = 1
        while locales.hasNext() {
            let entry = try #require(locales.next() as? String)
            #expect(!entry.isEmpty)
            #expect(!entry.hasSuffix("\0"))
            count += 1
        }
        #expect(count >= 1)
    }
}
