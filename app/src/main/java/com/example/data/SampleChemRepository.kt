package com.example.data

import com.example.R
import com.example.model.AnalysisSource
import com.example.model.EvidenceLevel
import com.example.model.ExposureRoute
import com.example.model.IngredientInfo
import com.example.model.ProductAnalysis
import com.example.model.ProductCategory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object SampleChemRepository {

    val ingredientCatalog: List<IngredientInfo> = listOf(
        // --- SOLVENTS, MOISTURIZERS & COSMETIC / PERSONAL CARE ---
        IngredientInfo(
            id = "aqua",
            inciName = "Aqua",
            commonNameTr = "Saf Su",
            commonNameEn = "Purified Water",
            casNumber = "7732-18-5",
            ecNumber = "231-791-2",
            formula = "H₂O",
            categoryTr = "Çözücü / Taşıyıcı Baz",
            categoryEn = "Solvent / Base Carrier",
            propertiesTr = "İçecek, gıda, kozmetik ve ev bakım formülasyonlarında diğer bileşenleri çözen ve seyrelten temel taşıyıcı sıvıdır.",
            propertiesEn = "Primary carrier solvent used to dissolve and dilute ingredients in beverages, foods, cosmetics, and cleaners.",
            potentialEffectsTr = listOf(
                "Normal kullanımda bilinen bir toksik etki taşımaz.",
                "Sık su teması tek başına cilt bariyerinde geçici kuruluğa eşlik edebilir."
            ),
            potentialEffectsEn = listOf(
                "No adverse toxicological effect under normal consumer use.",
                "Frequent prolonged water contact can contribute to mild temporary skin dryness."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL, ExposureRoute.DERMAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Tüketici ürünlerinde temel çözücü olarak güvenlilik profili uzun süreli kullanıma dayalı olarak yerleşiktir.",
            establishedEvidenceEn = "Safety profile as a primary formulation solvent is well established across long-standing consumer use.",
            uncertainOrMissingDataTr = "Üründeki suyun saflık derecesi (deiyonize, distile vb.) ve bileşen seyreltme oranı etikette belirtilmez.",
            uncertainOrMissingDataEn = "Exact water purification grade and dilution ratios with co-formulants are not specified on standard labels.",
            contextNoteTr = "Tek başına değil, formül içindeki koruyucu sistemin gerekliliğini belirleyen ana ortam olarak değerlendirilir.",
            contextNoteEn = "Evaluated as the formulation medium that determines preservation requirements rather than as an active hazard."
        ),
        IngredientInfo(
            id = "glycerin",
            inciName = "Glycerin",
            commonNameTr = "Gliserin (E422)",
            commonNameEn = "Glycerol (E422)",
            casNumber = "56-81-5",
            ecNumber = "200-289-5",
            eCode = "E422",
            formula = "C₃H₈O₃",
            categoryTr = "Nem Tutucu (Hümektan)",
            categoryEn = "Humectant",
            propertiesTr = "Hem kozmetikte cilde nem çekmek hem de paketli gıdalarda nem dengesini korumak için kullanılan suda çözünür poliol bileşiğidir.",
            propertiesEn = "Water-soluble polyol used in cosmetics to retain skin moisture and in packaged foods as a humectant.",
            potentialEffectsTr = listOf(
                "Genel cilt ve gıda kullanımında iyi tolere edilir.",
                "Çok yüksek oral alımlarda nadiren hafif sindirim hassasiyeti görülebilir."
            ),
            potentialEffectsEn = listOf(
                "Generally well tolerated in both topical and food applications.",
                "High oral intakes may occasionally cause mild gastrointestinal sensitivity."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Topikal ve gıda katkı maddesi (E422) olarak düşük toksisite ve tahriş profili iyi belgelenmiştir.",
            establishedEvidenceEn = "Low toxicity and low irritation profile in topical and E422 food uses are well documented.",
            uncertainOrMissingDataTr = "Bitkisel veya sentetik üretim kökeni standart etikette her zaman belirtilmez.",
            uncertainOrMissingDataEn = "Plant-derived vs. synthetic production origin is not always disclosed on standard labels.",
            contextNoteTr = "Durulanan ürünlerde etkisi kısa sürelidir; ciltte kalan formüllerde ve gıdalarda nem tutma işlevi belirginleşir.",
            contextNoteEn = "Brief contact in rinse-off cleansers; primary humectant role occurs in leave-on creams and packaged foods."
        ),
        IngredientInfo(
            id = "sles",
            inciName = "Sodium Laureth Sulfate",
            commonNameTr = "Sodyum Lauret Sülfat (SLES)",
            commonNameEn = "Sodium Laureth Sulfate",
            casNumber = "68585-34-2",
            ecNumber = "500-223-8",
            formula = "CH₃(CH₂)₁₁(OCH₂CH₂)ₙOSO₃Na",
            categoryTr = "Anyonik Yüzey Aktif Madde",
            categoryEn = "Anionic Surfactant",
            propertiesTr = "Şampuan, duş jeli ve temizleyicilerde yağ ve kiri sudan arındırmak için köpürme sağlayan temizleyici bileşendir.",
            propertiesEn = "Cleansing surfactant that lowers surface tension and generates foam in washes and shampoos.",
            potentialEffectsTr = listOf(
                "Yüksek konsantrasyonda veya uzun süreli temasta cilt ve göz tahrişine yol açabilir.",
                "Durulanan ürünlerde yardımcı yüzey aktiflerle tahriş potansiyeli azaltılır."
            ),
            potentialEffectsEn = listOf(
                "May cause skin or eye irritation at high concentrations or prolonged contact.",
                "Irritation potential is moderated in rinse-off formulas paired with milder co-surfactants."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.OCULAR),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Yüzey aktif tahriş potansiyelinin konsantrasyon, temas süresi ve durulama durumuna bağlı olduğu yerleşiktir.",
            establishedEvidenceEn = "Surfactant irritation dependence on concentration, contact time, and rinsing is well established.",
            uncertainOrMissingDataTr = "Üretim sürecindeki etoksilasyon saflığı ve eser yan ürün düzeyleri tüketici etiketinde yer almaz.",
            uncertainOrMissingDataEn = "Manufacturing purity and trace ethoxylation byproduct levels are not listed on consumer labels.",
            contextNoteTr = "İçerikte yer alması ürünü otomatik olarak zararlı yapmaz; durulanan üründe % oranı ve formül dengesi kritik önemdedir.",
            contextNoteEn = "Presence alone does not classify a product as harmful; concentration and rinse-off use govern exposure."
        ),
        IngredientInfo(
            id = "sls",
            inciName = "Sodium Lauryl Sulfate",
            commonNameTr = "Sodyum Lauril Sülfat (SLS)",
            commonNameEn = "Sodium Lauryl Sulfate (SLS)",
            casNumber = "151-21-3",
            ecNumber = "205-788-1",
            formula = "C₁₂H₂₅NaO₄S",
            categoryTr = "Anyonik Yüzey Aktif Madde",
            categoryEn = "Anionic Surfactant",
            propertiesTr = "Diş macunu, şampuan ve deterjanlarda güçlü yağ çözme ve köpürme sağlayan klasik sülfat yüzey aktifidir.",
            propertiesEn = "Strong cleansing and foaming anionic surfactant found in toothpastes, shampoos, and detergents.",
            potentialEffectsTr = listOf(
                "Hassas ciltlerde veya aft eğilimli ağız mukozasında kuruluk ve tahriş oluşturabilir.",
                "Gözle doğrudan temasta tahriş edicidir."
            ),
            potentialEffectsEn = listOf(
                "Can cause dryness or irritation on sensitive skin or sensitive oral mucosa.",
                "Irritating upon direct eye contact."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.ORAL, ExposureRoute.OCULAR),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "SLES'e kıyasla daha yüksek cilt tahriş potansiyeline sahip olduğu ve etkisinin konsantrasyona bağlı olduğu iyi bilinmektedir.",
            establishedEvidenceEn = "Higher skin irritation potential compared with SLES and strong concentration dependence are well established.",
            uncertainOrMissingDataTr = "Üründeki kesin yüzde oranı ve diğer yatıştırıcı bileşenlerle tamponlanma derecesi etikette yazmaz.",
            uncertainOrMissingDataEn = "Exact formula percentage and buffering by soothing co-ingredients are omitted from labels.",
            contextNoteTr = "Diş macunu ve şampuan gibi durulanan ürünlerde kısa temas süresi nedeniyle risk düzeyi formül oranına bağlıdır.",
            contextNoteEn = "In rinse-off toothpastes and shampoos, short contact duration makes overall percentage decisive."
        ),
        IngredientInfo(
            id = "cocamidopropyl_betaine",
            inciName = "Cocamidopropyl Betaine",
            commonNameTr = "Kokamidopropil Betain",
            commonNameEn = "Cocamidopropyl Betaine",
            casNumber = "61789-40-0",
            ecNumber = "263-058-8",
            formula = "C₁₉H₃₈N₂O₃",
            categoryTr = "Amfoterik Yüzey Aktif Madde",
            categoryEn = "Amphoteric Surfactant",
            propertiesTr = "Köpük kalitesini artıran ve sert yüzey aktiflerin tahriş edici etkisini yumuşatan yardımcı temizleyicidir.",
            propertiesEn = "Secondary surfactant used to boost foam stability and soften harsher primary surfactants.",
            potentialEffectsTr = listOf(
                "Bazı hassas bireylerde nadir alerjik kontakt dermatit bildirilmiştir.",
                "Genellikle sert temizleyicilere kıyasla daha yumuşak bir cilt hissi sunar."
            ),
            potentialEffectsEn = listOf(
                "Occasional allergic contact dermatitis has been reported in sensitized individuals.",
                "Generally milder on skin compared with primary anionic surfactants alone."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.OCULAR),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Temas alerjisinin çoğunlukla üretim safsızlıklarıyla (amidoaminler) ilişkili olabildiği bilinmektedir.",
            establishedEvidenceEn = "Contact sensitization reports have been linked primarily to trace manufacturing impurities.",
            uncertainOrMissingDataTr = "Ham maddenin saflaştırma derecesi etiket bilgisinden anlaşılamaz.",
            uncertainOrMissingDataEn = "Raw material purification grade cannot be determined from the label.",
            contextNoteTr = "Durulanan ürünlerde kısa süreli cilt teması nedeniyle hassasiyet riski kişiden kişiye değişir.",
            contextNoteEn = "In rinse-off washes, short contact duration limits exposure, though individual sensitivity varies."
        ),
        IngredientInfo(
            id = "niacinamide",
            inciName = "Niacinamide",
            commonNameTr = "Niasinamid (B3 Vitamini)",
            commonNameEn = "Niacinamide (Vitamin B3)",
            casNumber = "98-92-0",
            ecNumber = "202-713-4",
            formula = "C₆H₆N₂O",
            categoryTr = "Cilt Bakım Aktifi / Vitamin",
            categoryEn = "Skin Conditioning Agent / Vitamin",
            propertiesTr = "Suda çözünen B3 vitamini türevidir; cilt bariyerini ve nem dengesini destekleyen bakım ürünlerinde kullanılır.",
            propertiesEn = "Water-soluble form of vitamin B3 widely used in skincare to support barrier lipids and tone.",
            potentialEffectsTr = listOf(
                "Düşük-orta yüzdelerde (%2-%5) genellikle çok iyi tolere edilir.",
                "Çok yüksek konsantrasyonlarda (%10 üzeri) hassas ciltte geçici kızarıklık görülebilir."
            ),
            potentialEffectsEn = listOf(
                "Generally well tolerated at typical 2%-5% concentrations.",
                "Higher concentrations (>10%) may trigger temporary flushing in sensitive skin."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Ciltte kalan ürünlerde bariyer desteği ve düşük hassasiyet profili iyi incelenmiştir.",
            establishedEvidenceEn = "Leave-on barrier support and low sensitization profile are well supported.",
            uncertainOrMissingDataTr = "Üründeki gerçek yüzde oranı etiket üzerinde çoğu zaman yazmaz.",
            uncertainOrMissingDataEn = "Exact percentage in the formula is frequently omitted on standard ingredient decks.",
            contextNoteTr = "Durulanan temizleyicide temas süresi kısa olduğundan etkisi ciltte kalan serumlara göre sınırlıdır.",
            contextNoteEn = "Brief contact in rinse-off cleansers limits activity compared with leave-on serums."
        ),
        IngredientInfo(
            id = "panthenol",
            inciName = "Panthenol",
            commonNameTr = "Pantenol (Provitamin B5)",
            commonNameEn = "Panthenol (Pro-Vitamin B5)",
            casNumber = "81-13-0",
            ecNumber = "201-327-3",
            formula = "C₉H₁₉NO₄",
            categoryTr = "Yatıştırıcı / Nemlendirici",
            categoryEn = "Soothing Humectant",
            propertiesTr = "Ciltte pantotenik aside dönüşerek nem tutmayı ve yüzey konforunu destekleyen B5 vitamini öncülüdür.",
            propertiesEn = "Vitamin B5 precursor that binds moisture and supports skin barrier comfort.",
            potentialEffectsTr = listOf(
                "Cilt ve saç bakımında çok düşük tahriş riskiyle iyi tolere edilir."
            ),
            potentialEffectsEn = listOf(
                "Well tolerated across skin and hair products with very low irritation potential."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Topikal nemlendirici ve yatıştırıcı kullanımı güvenli ve iyi belgelenmiştir.",
            establishedEvidenceEn = "Topical moisturizing and soothing safety profile is well documented.",
            uncertainOrMissingDataTr = "D-pantenol veya DL-pantenol izomer ayrımı standart etikette yer almaz.",
            uncertainOrMissingDataEn = "Specific isomer form is typically not specified on INCI labels.",
            contextNoteTr = "Genellikle yüzey aktif kaynaklı kuruluğu dengelemek için formüllere eklenir.",
            contextNoteEn = "Often included to balance dryness caused by cleansing surfactants."
        ),
        IngredientInfo(
            id = "salicylic_acid",
            inciName = "Salicylic Acid",
            commonNameTr = "Salisilik Asit (BHA)",
            commonNameEn = "Salicylic Acid",
            casNumber = "69-72-7",
            ecNumber = "200-712-3",
            formula = "C₇H₆O₃",
            categoryTr = "Keratolitik Aktif / Koruyucu",
            categoryEn = "Keratolytic / Exfoliant",
            propertiesTr = "Yağda çözünebilen beta-hidroksi asittir; gözenek temizleyici ve ölü deri arındırıcı ürünlerde kullanılır.",
            propertiesEn = "Oil-soluble beta-hydroxy acid used to exfoliate pores and surface skin cells.",
            potentialEffectsTr = listOf(
                "Hassas veya kuru ciltlerde soyulma, kuruluk ve güneş hassasiyetine yol açabilir.",
                "Geniş alanlarda yüksek konsantrasyonlarda dikkatli kullanım gerektirir."
            ),
            potentialEffectsEn = listOf(
                "May cause dryness, peeling, or sensitivity in dry or reactive skin.",
                "Requires attention to frequency and concentration on large body areas."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.OCULAR),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Topikal kullanım konsantrasyon sınırları ve keratolitik etkileri güçlü kanıta dayanır.",
            establishedEvidenceEn = "Topical keratolytic mechanism and concentration limits are strongly established.",
            uncertainOrMissingDataTr = "Ürünün pH değeri ve % oranı birlikte verilmediğinde serbest asit gücü tahmin edilemez.",
            uncertainOrMissingDataEn = "Free-acid bioavailability depends on both percentage and formula pH, which are rarely disclosed together.",
            contextNoteTr = "Durulanan temizleyicideki kısa temas, ciltte kalan toniğe göre daha düşük maruziyet sağlar.",
            contextNoteEn = "Rinse-off cleansers yield shorter exposure than leave-on exfoliating toners."
        ),
        IngredientInfo(
            id = "sodium_fluoride",
            inciName = "Sodium Fluoride",
            commonNameTr = "Sodyum Florür",
            commonNameEn = "Sodium Fluoride",
            casNumber = "7681-49-4",
            ecNumber = "231-667-8",
            formula = "NaF",
            categoryTr = "Ağız Bakımı / Çürük Önleyici",
            categoryEn = "Oral Care / Anticaries Agent",
            propertiesTr = "Diş macunu ve ağız gargaralarında diş minesini remineralize ederek çürük oluşumunu azaltan inorganik tuzdur.",
            propertiesEn = "Inorganic fluoride salt used in toothpastes and rinses to strengthen tooth enamel against decay.",
            potentialEffectsTr = listOf(
                "Topikal diş fırçalama sonrası tükürülerek kullanıldığında çürük önleyici etki gösterir.",
                "Küçük çocuklarda düzenli olarak fazla miktarda yutulması dental florozise yol açabilir."
            ),
            potentialEffectsEn = listOf(
                "Supports enamel remineralization when used topically and spat out after brushing.",
                "Repeated excessive ingestion in young children can contribute to dental fluorosis."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Topikal diş macunlarında çürük önleyici etkinliği ve yaşa göre miktar sınırları güçlü bilimsel kanıta dayanır.",
            establishedEvidenceEn = "Topical anticaries efficacy and age-appropriate pea-sized dosing guidance are strongly established.",
            uncertainOrMissingDataTr = "Farklı kaynaklardan (içme suyu, diş macunu) gelen toplam günlük florür alımı tek bir ürün etiketinden ölçülemez.",
            uncertainOrMissingDataEn = "Total aggregate daily fluoride intake across water and other sources cannot be computed from one tube label.",
            contextNoteTr = "Maruziyet şekli (fırçalayıp tükürmek vs. yutmak) değerlendirmeyi tamamen değiştirir.",
            contextNoteEn = "Usage route (topical brushing and spitting vs. swallowing) determines actual systemic exposure."
        ),
        IngredientInfo(
            id = "phenoxyethanol",
            inciName = "Phenoxyethanol",
            commonNameTr = "Fenoksietanol",
            commonNameEn = "Phenoxyethanol",
            casNumber = "122-99-6",
            ecNumber = "204-589-7",
            formula = "C₈H₁₀O₂",
            categoryTr = "Koruyucu (Kozmetik)",
            categoryEn = "Preservative",
            propertiesTr = "Su bazlı kozmetik ürünlerde bakteri ve küf üremesini önleyerek mikrobiyal güvenliği sağlayan koruyucudur.",
            propertiesEn = "Antimicrobial preservative that prevents bacterial and fungal growth in water-containing cosmetics.",
            potentialEffectsTr = listOf(
                "Gözle doğrudan temasta tahriş edici olabilir.",
                "Çok hassas veya hasarlı ciltlerde nadir hafif batma bildirilmiştir."
            ),
            potentialEffectsEn = listOf(
                "Can be irritating upon direct ocular contact.",
                "Occasional mild stinging reported on compromised skin."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.OCULAR),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Kozmetiklerde yaygın olarak %1 ve altı konsantrasyonlarda sınırlandırılan bir koruyucu olduğu bilinmektedir.",
            establishedEvidenceEn = "Widely regulated as a cosmetic preservative typically restricted to low concentrations (<=1%).",
            uncertainOrMissingDataTr = "Çoklu kozmetik kullanımından kaynaklanan günlük toplam kümülatif maruziyet tek etiketten hesaplanamaz.",
            uncertainOrMissingDataEn = "Aggregate cumulative exposure across multiple daily products cannot be estimated from a single label.",
            contextNoteTr = "Su içeren üründe koruyucu olmaması mikrobiyal bozulma riski doğurur.",
            contextNoteEn = "Water-based formulas require preservation to prevent microbial contamination."
        ),
        IngredientInfo(
            id = "parfum",
            inciName = "Parfum",
            commonNameTr = "Parfüm / Koku Karışımı",
            commonNameEn = "Fragrance / Parfum",
            casNumber = "Karışım (Değişken)",
            formula = "Çoklu Uçucu Bileşik",
            categoryTr = "Koku Bileşeni",
            categoryEn = "Fragrance Blend",
            propertiesTr = "Ürüne koku vermek amacıyla doğal esansiyel yağlar veya sentetik aromatik moleküllerden oluşturulan bileşen grubudur.",
            propertiesEn = "Generic label term covering natural essential oils or synthetic aromatic compounds added for scent.",
            potentialEffectsTr = listOf(
                "Koku alerjisi veya atopik eğilimi olan bireylerde kontakt hassasiyeti tetikleyebilir.",
                "Sprey ürünlerde solunum yolu hassasiyetini etkileyebilir."
            ),
            potentialEffectsEn = listOf(
                "May trigger contact sensitivity in individuals with fragrance allergy or atopic skin.",
                "Volatile fragrance components in sprays can irritate sensitive airways."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.INHALATION),
            evidenceLevel = EvidenceLevel.LIMITED,
            establishedEvidenceTr = "Koku bileşenlerinin hassas ciltlerde kontakt alerjenlerin sık nedenlerinden biri olduğu bilinmektedir.",
            establishedEvidenceEn = "Fragrance compounds as a class are recognized contributors to cosmetic contact sensitivity.",
            uncertainOrMissingDataTr = "'Parfum' ifadesi tek bir kimyasal değildir; alt bileşenlerin çoğu ve konsantrasyonları etikette açıklanmaz.",
            uncertainOrMissingDataEn = "Because 'Parfum' is an umbrella term, specific sub-ingredients and concentrations are usually undisclosed.",
            contextNoteTr = "Koku içermesi ürünü herkes için tehlikeli yapmaz; ancak koku hassasiyeti olanlar için bilgi boşluğu oluşturur.",
            contextNoteEn = "Presence does not render a product unsafe for all users, but creates a transparency gap."
        ),
        IngredientInfo(
            id = "limonene",
            inciName = "Limonene",
            commonNameTr = "Limonen",
            commonNameEn = "D-Limonene",
            casNumber = "5989-27-5",
            ecNumber = "227-813-5",
            formula = "C₁₀H₁₆",
            categoryTr = "Koku Alerjeni / Terpen",
            categoryEn = "Fragrance Terpene",
            propertiesTr = "Narenciye kabuklarında doğal olarak bulunan, hoş kokulu ve yağ çözücü uçucu terpen bileşiğidir.",
            propertiesEn = "Volatile cyclic terpene naturally found in citrus peels, used for citrus scent and degreasing.",
            potentialEffectsTr = listOf(
                "Hava ile oksitlendiğinde ciltte hassasiyet oluşturma potansiyeli artar.",
                "Yüzey temizleyicilerde kapalı alanda püskürtme ile solunabilir."
            ),
            potentialEffectsEn = listOf(
                "Upon air oxidation, hydroperoxides can increase skin sensitization potential.",
                "Can become airborne during indoor spray cleaning."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.INHALATION),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Oksitlenmiş türevlerinin cilt hassasiyetiyle ilişkili olduğu bilinmektedir.",
            establishedEvidenceEn = "Oxidized limonene derivatives are associated with skin sensitization.",
            uncertainOrMissingDataTr = "Raf ömrü boyunca oksidasyon düzeyi ve gerçek % miktarı etikette görünmez.",
            uncertainOrMissingDataEn = "Oxidation state and exact concentration are not shown on labels.",
            contextNoteTr = "Durulanan ürünlerde düşük yüzdede genellikle sorun oluşturmaz.",
            contextNoteEn = "Risk depends on concentration, stabilization, and rinse-off vs. spray use."
        ),
        IngredientInfo(
            id = "linalool",
            inciName = "Linalool",
            commonNameTr = "Linalool",
            commonNameEn = "Linalool",
            casNumber = "78-70-6",
            ecNumber = "201-134-4",
            formula = "C₁₀H₁₈O",
            categoryTr = "Koku Alerjeni / Terpen Alkol",
            categoryEn = "Fragrance Terpene Alcohol",
            propertiesTr = "Lavanta ve bergamot gibi bitkilerde doğal olarak bulunan çiçeksi koku bileşenidir.",
            propertiesEn = "Naturally occurring floral terpene alcohol found in lavender, bergamot, and scented products.",
            potentialEffectsTr = listOf(
                "Oksidasyona uğradığında duyarlı bireylerde kontakt alerjiye katkıda bulunabilir."
            ),
            potentialEffectsEn = listOf(
                "When oxidized by air exposure, may contribute to allergic contact dermatitis in sensitized skin."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.INHALATION),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Koku alerjeni olarak beyan edilmesi gereken bileşenler arasında yer alır.",
            establishedEvidenceEn = "Recognized fragrance allergen requiring declaration above regulatory thresholds.",
            uncertainOrMissingDataTr = "Ürünün açık kalma süresine bağlı oksidasyon miktarı etiketten izlenemez.",
            uncertainOrMissingDataEn = "Oxidation extent after opening cannot be tracked from packaging alone.",
            contextNoteTr = "Düşük oranlarda ve serin ortamda saklanan ürünlerde oksidasyon daha yavaştır.",
            contextNoteEn = "Freshness, antioxidants, and rinse-off use reduce sensitization likelihood."
        ),
        IngredientInfo(
            id = "methylisothiazolinone",
            inciName = "Methylisothiazolinone",
            commonNameTr = "Metilizotiyazolinon (MIT)",
            commonNameEn = "Methylisothiazolinone",
            casNumber = "2682-20-4",
            ecNumber = "220-239-6",
            formula = "C₄H₅NOS",
            categoryTr = "İzotiyazolinon Koruyucu",
            categoryEn = "Isothiazolinone Preservative",
            propertiesTr = "Çok düşük dozlarda bakteri ve mantarlara karşı güçlü etki gösteren sentetik koruyucudur.",
            propertiesEn = "Potent synthetic preservative active against bacteria and fungi at low ppm concentrations.",
            potentialEffectsTr = listOf(
                "Duyarlı bireylerde alerjik kontakt dermatiti tetikleyebilir.",
                "Ciltte kalan ürünler yerine çok düşük oranlarda durulanan ve temizlik ürünlerinde görülür."
            ),
            potentialEffectsEn = listOf(
                "Recognized contact allergen capable of triggering allergic contact dermatitis in sensitized individuals.",
                "Restricted in leave-on cosmetics; encountered mainly in cleaners or strictly limited rinse-off formulas."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.INHALATION),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Alerjik temas duyarlılığı ile ilişkisi dermatolojik çalışmalarla güçlü biçimde ortaya konmuştur.",
            establishedEvidenceEn = "Strong dermatological evidence links MIT to allergic contact sensitization.",
            uncertainOrMissingDataTr = "Milyonda bir (ppm) düzeyi etiket bilgisinden okunamaz.",
            uncertainOrMissingDataEn = "Exact ppm concentration cannot be read from the label.",
            contextNoteTr = "Durulanan veya yüzey temizleyici bağlamında eldiven kullanımı temas riskini azaltır.",
            contextNoteEn = "Rinse-off vs. leave-on context and glove use during cleaning are decisive."
        ),
        IngredientInfo(
            id = "titanium_dioxide",
            inciName = "Titanium Dioxide",
            commonNameTr = "Titanyum Dioksit (E171)",
            commonNameEn = "Titanium Dioxide (E171)",
            casNumber = "13463-67-7",
            ecNumber = "236-675-5",
            eCode = "E171",
            formula = "TiO₂",
            categoryTr = "Mineral Pigment / UV Filtresi",
            categoryEn = "Mineral Pigment / UV Filter",
            propertiesTr = "Güneş kremleri ve diş macunlarında beyaz opaklık ve UV yansıtma sağlayan mineral bileşiktir; geçmişte bazı gıdalarda renk verici olarak da kullanılmıştır.",
            propertiesEn = "Inorganic mineral used for white opacity in toothpaste/sunscreen and historically as E171 food colorant.",
            potentialEffectsTr = listOf(
                "Sağlam cilt üzerine krem formunda sürüldüğünde cilt emilimi yok denecek kadar azdır.",
                "Gıda (oral) kullanımında parçacık boyutu ve genotoksisite belirsizlikleri nedeniyle bazı bölgelerde kısıtlanmıştır."
            ),
            potentialEffectsEn = listOf(
                "Negligible penetration through intact skin in topical creams and sunscreens.",
                "Oral food additive use (E171) has faced restrictions in some jurisdictions due to nanoparticle uncertainty."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.INHALATION, ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.LIMITED,
            establishedEvidenceTr = "Topikal krem kullanımında sağlam deriden emiliminin son derece düşük olduğu yerleşiktir.",
            establishedEvidenceEn = "Minimal dermal absorption through intact skin in creams is well supported.",
            uncertainOrMissingDataTr = "Nano/mikro parçacık boyutu ve yutma yoluyla uzun dönem birikim verileri formülasyona göre değişir.",
            uncertainOrMissingDataEn = "Particle size distribution and oral long-term accumulation metrics vary by grade.",
            contextNoteTr = "Maruziyet yolu (topikal krem vs. sprey soluma vs. yutulan gıda E171) değerlendirmeyi tamamen değiştirir.",
            contextNoteEn = "Exposure route (topical cream vs. inhaled spray vs. ingested E171) fundamentally alters risk assessment."
        ),

        // --- HOUSEHOLD CLEANING ---
        IngredientInfo(
            id = "benzalkonium_chloride",
            inciName = "Benzalkonium Chloride",
            commonNameTr = "Benzalkonyum Klorür",
            commonNameEn = "Benzalkonium Chloride",
            casNumber = "8001-54-5",
            ecNumber = "264-151-6",
            formula = "Kuaterner Amonyum Tuzu",
            categoryTr = "Katyonik Biyosit / Dezenfektan",
            categoryEn = "Quaternary Ammonium Disinfectant",
            propertiesTr = "Ev tipi dezenfektanlarda ve yüzey temizleyicilerde mikroorganizmaları etkisiz hale getiren katyonik bileşiktir.",
            propertiesEn = "Quaternary ammonium compound used in household disinfectants and wipes for antimicrobial action.",
            potentialEffectsTr = listOf(
                "Konsantre çözeltilerde cilt ve göz tahrişine yol açabilir.",
                "Sprey formunda kapalı ortamda solunması solunum yolunu rahatsız edebilir."
            ),
            potentialEffectsEn = listOf(
                "Concentrated solutions can cause skin and eye irritation.",
                "Aerosolized sprays in poorly ventilated rooms may irritate airways."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.INHALATION, ExposureRoute.OCULAR),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Konsantrasyon arttıkça cilt/göz tahriş edici etkisinin yükseldiği iyi bilinmektedir.",
            establishedEvidenceEn = "Concentration-dependent skin and eye irritation is well established.",
            uncertainOrMissingDataTr = "Düşük düzeyde uzun süreli ev içi inhalasyon maruziyeti ve direnç etkileri hâlâ araştırılmaktadır.",
            uncertainOrMissingDataEn = "Long-term low-level indoor inhalation effects remain an area of ongoing study.",
            contextNoteTr = "Havalandırma sağlamak ve eldiven kullanmak maruziyeti belirgin biçimde düşürür.",
            contextNoteEn = "Ventilation and avoiding bare-skin contact substantially reduce exposure."
        ),
        IngredientInfo(
            id = "laureth_7",
            inciName = "Laureth-7",
            commonNameTr = "Lauret-7 (İyonik Olmayan Yüzey Aktif)",
            commonNameEn = "Laureth-7 (Nonionic Surfactant)",
            casNumber = "3055-97-8",
            ecNumber = "221-283-9",
            formula = "C₂₆H₅₄O₈",
            categoryTr = "İyonik Olmayan Yüzey Aktif",
            categoryEn = "Nonionic Surfactant",
            propertiesTr = "Yağlı kirleri parçalayan ve sert sularda dahi temizleme sunan etoksilatlı yağ alkolüdür.",
            propertiesEn = "Ethoxylated fatty alcohol surfactant effective at lifting grease in household cleaners.",
            potentialEffectsTr = listOf(
                "Seyreltilmemiş temizleyicilerle uzun temas ciltte kuruluk veya tahrişe neden olabilir.",
                "Gözle temasta tahriş edicidir."
            ),
            potentialEffectsEn = listOf(
                "Prolonged contact with undiluted cleaner may dry or irritate skin.",
                "Irritating upon direct eye contact."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.OCULAR),
            evidenceLevel = EvidenceLevel.LIMITED,
            establishedEvidenceTr = "Yüzey aktif tahrişinin konsantrasyonla ilişkili olduğu bilinmektedir.",
            establishedEvidenceEn = "Concentration-dependent irritation profile is recognized.",
            uncertainOrMissingDataTr = "Formül içi tam oran etikette yalnızca aralık (ör. <%5) olarak verilir.",
            uncertainOrMissingDataEn = "Precise percentage is typically disclosed only as a broad range (e.g., <5%).",
            contextNoteTr = "Eldiven kullanımı ve yüzey durulama talimatlarına uyulması cilt temasını en aza indirir.",
            contextNoteEn = "Wearing gloves and rinsing treated surfaces minimizes dermal exposure."
        ),
        IngredientInfo(
            id = "propylene_glycol",
            inciName = "Propylene Glycol",
            commonNameTr = "Propilen Glikol (E1520)",
            commonNameEn = "Propylene Glycol (E1520)",
            casNumber = "57-55-6",
            ecNumber = "200-338-0",
            eCode = "E1520",
            formula = "C₃H₈O₂",
            categoryTr = "Çözücü / Taşıyıcı",
            categoryEn = "Solvent / Carrier",
            propertiesTr = "Kozmetiklerde, temizleyicilerde ve bazı gıda aromalarında aktif maddeleri çözen berrak taşıyıcı sıvıdır.",
            propertiesEn = "Clear carrier solvent used across cosmetics, cleaners, and select food flavorings.",
            potentialEffectsTr = listOf(
                "Düşük oranlarda genellikle iyi tolere edilir.",
                "Yüksek konsantrasyonda hassas ciltte tahriş veya nadir alerjik reaksiyon bildirilmiştir."
            ),
            potentialEffectsEn = listOf(
                "Generally well tolerated at low percentages.",
                "Higher concentrations on sensitive skin can cause irritation or rare sensitization."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.INHALATION, ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Düşük düzeyde güvenli kullanım aralığı iyi incelenmiştir.",
            establishedEvidenceEn = "Low-concentration tolerance in consumer products is well characterized.",
            uncertainOrMissingDataTr = "Sprey formunda solunmasına yönelik uzun dönem ev içi veriler daha sınırlıdır.",
            uncertainOrMissingDataEn = "Long-term indoor inhalation data for aerosolized products are more limited.",
            contextNoteTr = "İçerik sıralamasındaki konumu yaklaşık kullanım oranı hakkında kabaca fikir verebilir.",
            contextNoteEn = "Position in the ingredient deck offers an approximate clue about relative amount."
        ),
        IngredientInfo(
            id = "sodium_hypochlorite",
            inciName = "Sodium Hypochlorite",
            commonNameTr = "Sodyum Hipoklorit (Çamaşır Suyu Aktifi)",
            commonNameEn = "Sodium Hypochlorite",
            casNumber = "7681-52-9",
            ecNumber = "231-668-3",
            formula = "NaClO",
            categoryTr = "Oksitleyici Ağartıcı / Dezenfektan",
            categoryEn = "Oxidizing Bleach / Disinfectant",
            propertiesTr = "Ev tipi çamaşır sularında leke çıkarma ve güçlü dezenfeksiyon sağlayan alkali oksitleyici bileşiktir.",
            propertiesEn = "Alkaline oxidizing agent in household bleach used for whitening and disinfection.",
            potentialEffectsTr = listOf(
                "Seyreltilmemiş halde cilt ve gözlerde ciddi tahriş ve kimyasal yanık riski taşır.",
                "Asitli temizleyicilerle (tuz ruhu, sirke vb.) karıştırıldığında toksik klor gazı açığa çıkarır."
            ),
            potentialEffectsEn = listOf(
                "Undiluted solutions can cause severe skin and eye irritation.",
                "Mixing with acids (vinegar, descalers) releases toxic chlorine gas."
            ),
            exposureRoutes = listOf(ExposureRoute.INHALATION, ExposureRoute.DERMAL, ExposureRoute.OCULAR),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Asitlerle veya amonyakla karıştırılmaması gerektiği ve tahriş edici buhar riski bilimsel olarak kesin biçimde yerleşiktir.",
            establishedEvidenceEn = "Reactive chlorine gas hazard when mixed with acids/ammonia and irritant vapor profile are firmly established.",
            uncertainOrMissingDataTr = "Kapalı alandaki anlık buhar yoğunluğu ortam büyüklüğüne ve havalandırmaya göre büyük ölçüde değişir.",
            uncertainOrMissingDataEn = "Actual indoor vapor concentration varies dramatically with room size and ventilation.",
            contextNoteTr = "Doğru seyreltme, açık pencereyle havalandırma, eldiven kullanımı ve başka kimyasallarla karıştırmama esastır.",
            contextNoteEn = "Proper dilution, ventilation, gloves, and never mixing with other cleaners govern safe use."
        ),
        IngredientInfo(
            id = "sodium_carbonate",
            inciName = "Sodium Carbonate",
            commonNameTr = "Sodyum Karbonat (Çamaşır Sodası / E500)",
            commonNameEn = "Sodium Carbonate (E500)",
            casNumber = "497-19-8",
            ecNumber = "207-838-8",
            eCode = "E500",
            formula = "Na₂CO₃",
            categoryTr = "Alkali Temizleyici / Asitlik Düzenleyici",
            categoryEn = "Alkaline Builder / Acidity Regulator",
            propertiesTr = "Deterjanlarda su sertliğini yumuşatan ve yağı çözen alkali tuzdur; gıdalarda E500 koduyla asitlik düzenleyici olarak da bulunur.",
            propertiesEn = "Alkaline salt softening hard water in detergents; also used as E500 acidity regulator in food.",
            potentialEffectsTr = listOf(
                "Toz deterjan formunda gözle temasta veya nemli ciltle uzun temasta alkali tahriş yapabilir.",
                "Gıdada çok küçük miktarlarda asitlik dengeleyici olarak iyi tolere edilir."
            ),
            potentialEffectsEn = listOf(
                "Powdered detergent concentrations can irritate eyes and moist skin.",
                "Well tolerated in trace food-grade acidity-regulating levels."
            ),
            exposureRoutes = listOf(ExposureRoute.DERMAL, ExposureRoute.OCULAR, ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Alkali tahrişin derişimle orantılı olduğu ve gıda kullanımının güvenli aralığı yerleşiktir.",
            establishedEvidenceEn = "Concentration-dependent alkaline irritation and food-grade safety profile are well established.",
            uncertainOrMissingDataTr = "Deterjan içindeki serbest alkalilik derecesi pakette ayrıntılı verilmez.",
            uncertainOrMissingDataEn = "Exact free-alkalinity contribution in blended detergents is not itemized.",
            contextNoteTr = "Kullanım alanı (gıda E500 vs. çamaşır deterjanı) maruziyet profilini tamamen değiştirir.",
            contextNoteEn = "Application context (trace E500 in food vs. concentrated laundry powder) dictates exposure."
        ),

        // --- FOOD & BEVERAGE ADDITIVES / E-CODES ---
        IngredientInfo(
            id = "citric_acid",
            inciName = "Citric Acid",
            commonNameTr = "Sitrik Asit (E330 / Limon Tuzu)",
            commonNameEn = "Citric Acid (E330)",
            casNumber = "77-92-9",
            ecNumber = "201-069-1",
            eCode = "E330",
            formula = "C₆H₈O₇",
            categoryTr = "Asitlik Düzenleyici / pH Dengeleyici",
            categoryEn = "Acidity Regulator / pH Adjuster",
            propertiesTr = "Narenciyede doğal bulunan organik asittir; içeceklerde ekşilik ve koruma, kozmetikte ise pH dengesi sağlar.",
            propertiesEn = "Weak organic acid naturally present in citrus fruits, used for tartness in drinks and pH control in cosmetics.",
            potentialEffectsTr = listOf(
                "Gıda ve içeceklerde yaygın tüketimde güvenlidir; ancak çok sık asidik içecek tüketimi diş minesinde aşınmaya katkıda bulunabilir.",
                "Asidik temizleyicilerde yüksek oranda gözle temasta yanma yapabilir."
            ),
            potentialEffectsEn = listOf(
                "Safe across normal dietary intake, though frequent sipping of acidic drinks can contribute to dental enamel erosion.",
                "Higher concentrations in descaling cleaners can irritate eyes."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL, ExposureRoute.DERMAL, ExposureRoute.OCULAR),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Gıda (E330) ve kozmetik pH tamponlama amaçlı kullanımının güvenlilik profili güçlü kanıta dayanır.",
            establishedEvidenceEn = "Safety profile in food (E330) and cosmetic pH buffering is thoroughly established.",
            uncertainOrMissingDataTr = "Ürünün nihai pH değeri ve toplam titre edilebilir asitliği etikette yer almaz.",
            uncertainOrMissingDataEn = "Final product pH and titratable acidity are not printed on labels.",
            contextNoteTr = "İçeceklerde diş teması süresi, kozmetikte ise nihai ürün pH'ı belirleyicidir.",
            contextNoteEn = "Beverage contact time on teeth vs. final formula pH in skincare determines real impact."
        ),
        IngredientInfo(
            id = "sodium_benzoate",
            inciName = "Sodium Benzoate",
            commonNameTr = "Sodyum Benzoat (E211)",
            commonNameEn = "Sodium Benzoate (E211)",
            casNumber = "532-32-1",
            ecNumber = "208-534-8",
            eCode = "E211",
            formula = "C₇H₅NaO₂",
            categoryTr = "Koruyucu (Gıda & Kozmetik)",
            categoryEn = "Preservative (Food & Cosmetic)",
            propertiesTr = "Asidik içeceklerde, soslarda ve bazı kozmetiklerde maya, küf ve bakteri üremesini önleyen koruyucu tuzdur.",
            propertiesEn = "Preservative salt preventing yeast, mold, and bacterial spoilage in acidic drinks, sauces, and cosmetics.",
            potentialEffectsTr = listOf(
                "Hassas bireylerde nadir olarak geçici cilt kızarıklığı veya hafif hassasiyet bildirilmiştir.",
                "Askorbik asit (C vitamini) ile birlikte ısı/ışık altında eser düzeyde benzen oluşumu olasılığı geçmişte incelenmiştir."
            ),
            potentialEffectsEn = listOf(
                "Transient mild flushing or sensitivity reported rarely in sensitive individuals.",
                "Trace benzene formation when combined with ascorbic acid under heat/light has been studied historically."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL, ExposureRoute.DERMAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Kabul edilebilir günlük alım (ADI) sınırları içinde gıdalarda koruyucu etkinliği ve metabolizması iyi tanımlanmıştır.",
            establishedEvidenceEn = "Metabolism and safety within acceptable daily intake (ADI) limits are well characterized.",
            uncertainOrMissingDataTr = "Üründeki kesin mg/L düzeyi ve depolama sırasında sıcaklığa maruz kalıp kalmadığı etiketten anlaşılamaz.",
            uncertainOrMissingDataEn = "Exact mg/L level and warehouse heat/light storage history cannot be seen on the label.",
            contextNoteTr = "Üreticiler formülasyon pH'ı ve şelatlayıcılarla bu etkileşimi kontrol eder; serin saklama önemlidir.",
            contextNoteEn = "Formulation controls and cool storage minimize unwanted interactions; dose remains key."
        ),
        IngredientInfo(
            id = "potassium_sorbate",
            inciName = "Potassium Sorbate",
            commonNameTr = "Potasyum Sorbat (E202)",
            commonNameEn = "Potassium Sorbate (E202)",
            casNumber = "24634-61-5",
            ecNumber = "246-376-1",
            eCode = "E202",
            formula = "C₆H₇KO₂",
            categoryTr = "Koruyucu (Küf/Maya Önleyici)",
            categoryEn = "Preservative (Antifungal)",
            propertiesTr = "Sorbik asidin potasyum tuzudur; peynir, unlu mamuller, içecekler ve kişisel bakım ürünlerinde küf ve mayayı önler.",
            propertiesEn = "Potassium salt of sorbic acid used to inhibit mold and yeast in foods, drinks, and skincare.",
            potentialEffectsTr = listOf(
                "Vücutta yağ asitlerine benzer şekilde metabolize olur; normal gıda dozlarında düşük toksisite gösterir.",
                "Topikal ürünlerde çok hassas ciltlerde nadir hafif batma yapabilir."
            ),
            potentialEffectsEn = listOf(
                "Metabolized similarly to fatty acids with low oral toxicity at permitted food levels.",
                "Rare mild stinging reported on very reactive skin in topical products."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL, ExposureRoute.DERMAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Küf toksinlerinin (mikotoksin) önlenmesindeki rolü ve gıda güvenliliği kapsamlı biçimde değerlendirilmiştir.",
            establishedEvidenceEn = "Role in preventing mold spoilage and safety profile at permitted ADI levels are well established.",
            uncertainOrMissingDataTr = "Porsiyon başına kesin miligram miktarı etikette yazmaz.",
            uncertainOrMissingDataEn = "Exact milligram content per serving is not printed on packaging.",
            contextNoteTr = "Gıdada küf oluşumunu önleyerek bozulma kaynaklı başka riskleri engelleme işlevi görür.",
            contextNoteEn = "Prevents fungal spoilage and associated mycotoxin risk in packaged foods."
        ),
        IngredientInfo(
            id = "sodium_nitrite",
            inciName = "Sodium Nitrite",
            commonNameTr = "Sodyum Nitrit (E250)",
            commonNameEn = "Sodium Nitrite (E250)",
            casNumber = "7632-00-0",
            ecNumber = "231-555-9",
            eCode = "E250",
            formula = "NaNO₂",
            categoryTr = "Et Koruyucu / Kürleme Tuzu",
            categoryEn = "Curing Salt / Preservative",
            propertiesTr = "Sucuk, salam ve sosis gibi işlenmiş etlerde ölümcül Clostridium botulinum bakterisinin üremesini engelleyen ve rengi koruyan koruyucudur.",
            propertiesEn = "Curing agent in processed meats that prevents Clostridium botulinum toxin growth and preserves pink color.",
            potentialEffectsTr = listOf(
                "Yüksek ısıda pişirme (kızartma) veya mide ortamında aminlerle birleşerek nitrosamin oluşumuna katkıda bulunabilir.",
                "Sık ve yüksek miktarda işlenmiş et tüketimiyle ilişkili riskler bilimsel olarak incelenmiştir."
            ),
            potentialEffectsEn = listOf(
                "Can form nitrosamines when reacting with amines during high-heat frying or digestion.",
                "High habitual intake of nitrite-cured processed meats has been studied in relation to long-term health outcomes."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Botulizmi önleme işlevi ile yüksek ısıda nitrosamin oluşumu arasındaki mekanizma yerleşik bilimsel bilgidir.",
            establishedEvidenceEn = "Botulism prevention role and nitrosamine formation chemistry under high heat are well established.",
            uncertainOrMissingDataTr = "Üründeki kalıntı nitrit miktarı, askorbik asit (E300) ile ne ölçüde dengelendiği ve tüketicinin pişirme sıcaklığı etiketten bilinemez.",
            uncertainOrMissingDataEn = "Residual nitrite level, inhibition by added ascorbate, and consumer cooking temperature are unknown from the label.",
            contextNoteTr = "Tüketim sıklığı, porsiyon miktarı, E300 (C vitamini) eşliği ve yakmadan pişirme koşulları belirleyicidir.",
            contextNoteEn = "Consumption frequency, portion size, ascorbate co-formulation, and cooking method strongly affect risk."
        ),
        IngredientInfo(
            id = "phosphoric_acid",
            inciName = "Phosphoric Acid",
            commonNameTr = "Fosforik Asit (E338)",
            commonNameEn = "Phosphoric Acid (E338)",
            casNumber = "7664-38-2",
            ecNumber = "231-633-2",
            eCode = "E338",
            formula = "H₃PO₄",
            categoryTr = "Asitlik Düzenleyici (İçecek)",
            categoryEn = "Acidulant (Beverages)",
            propertiesTr = "Kolalı gazlı içeceklere karakteristik keskin tat ve asidik pH kazandıran inorganik asittir.",
            propertiesEn = "Inorganic acid providing sharp tartness and acidity in cola-style carbonated beverages.",
            potentialEffectsTr = listOf(
                "Düşük pH nedeniyle sık ve uzun süreli tüketimde diş minesini aşındırabilir.",
                "Yüksek miktarda fosfat alımı böbrek fonksiyonu kısıtlı bireylerde fosfor dengesi açısından önem taşır."
            ),
            potentialEffectsEn = listOf(
                "Low beverage pH can contribute to tooth enamel erosion with frequent sipping.",
                "High dietary phosphate loads matter especially for individuals managing impaired kidney function."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Asidik içeceklerin diş minesi üzerindeki aşındırıcı etkisi ve fosfat metabolizması iyi bilinmektedir.",
            establishedEvidenceEn = "Enamel erosion potential of acidic drinks and phosphate metabolism are well documented.",
            uncertainOrMissingDataTr = "Kutu veya şişedeki kesin toplam fosfor miktarı (mg) standart besin tablosunda her zaman ayrı yazılmaz.",
            uncertainOrMissingDataEn = "Exact milligram phosphorus per serving is often omitted from standard nutrition panels.",
            contextNoteTr = "Ara sıra tüketim ile her gün yüksek hacimde tüketim arasında maruziyet farkı çok büyüktür.",
            contextNoteEn = "Occasional consumption differs sharply from heavy daily intake."
        ),
        IngredientInfo(
            id = "caramel_iv",
            inciName = "Sulphite Ammonia Caramel",
            commonNameTr = "Amonyum Sülfit Karamel (E150d)",
            commonNameEn = "Caramel IV / Sulphite Ammonia Caramel (E150d)",
            casNumber = "8028-89-5",
            ecNumber = "232-435-9",
            eCode = "E150d",
            formula = "Karbonhidrat Polimer Karışımı",
            categoryTr = "Gıda Renklendiricisi",
            categoryEn = "Food Colorant",
            propertiesTr = "Kolalı içecekler, soslar ve bazı fırıncılık ürünlerine koyu kahverengi renk veren karamel sınıfı renklendiricidir.",
            propertiesEn = "Dark brown caramel colorant used in colas, dark sauces, and baked goods.",
            potentialEffectsTr = listOf(
                "Üretim sürecinde eser miktarda 4-metilimidazol (4-MEI) yan ürünü oluşabilmesi nedeniyle saflık sınırları tanımlanmıştır."
            ),
            potentialEffectsEn = listOf(
                "Trace 4-methylimidazole (4-MEI) byproduct levels formed during processing are subject to purity specifications."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.LIMITED,
            establishedEvidenceTr = "Renklendirici olarak yasal kullanım limitleri içinde akut toksisitesinin düşük olduğu bilinmektedir.",
            establishedEvidenceEn = "Low acute toxicity within regulated food colorant specifications is established.",
            uncertainOrMissingDataTr = "Üründeki kesin 4-MEI yan ürün düzeyi tüketici etiketinde belirtilmez; düşük doz uzun dönem insan verileri sınırlıdır.",
            uncertainOrMissingDataEn = "Actual trace 4-MEI content is not listed on packaging, and low-dose human data remain limited.",
            contextNoteTr = "Yalnızca E150d içermesi ürünün risk düzeyini tek başına belirlemez; günlük içecek miktarı önemlidir.",
            contextNoteEn = "Presence alone does not quantify exposure; total beverage volume and manufacturing purity determine intake."
        ),
        IngredientInfo(
            id = "aspartame",
            inciName = "Aspartame",
            commonNameTr = "Aspartam (E951)",
            commonNameEn = "Aspartame (E951)",
            casNumber = "22839-47-0",
            ecNumber = "245-261-3",
            eCode = "E951",
            formula = "C₁₄H₁₈N₂O₅",
            categoryTr = "Yapay Tatlandırıcı",
            categoryEn = "Non-Nutritive Sweetener",
            propertiesTr = "Şekerden yaklaşık 200 kat daha tatlı olan, vücutta fenilalanin, aspartik asit ve metanole parçalanan düşük kalorili tatlandırıcıdır.",
            propertiesEn = "High-intensity sweetener (~200x sweeter than sugar) broken down into phenylalanine, aspartic acid, and trace methanol.",
            potentialEffectsTr = listOf(
                "Fenilketonüri (PKU) hastalığı olan bireyler fenilalanin içeriği nedeniyle bu maddeyi tüketmemelidir.",
                "Genel popülasyonda yüksek doz uzun dönem etkileri konusunda bilimsel tartışmalar sürmektedir."
            ),
            potentialEffectsEn = listOf(
                "Individuals with phenylketonuria (PKU) must avoid aspartame because it releases phenylalanine.",
                "Long-term low-dose outcomes in the general population remain an active subject of scientific debate."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.LIMITED,
            establishedEvidenceTr = "Fenilketonüri hastaları için riski ve vücuttaki sindirim yıkım ürünleri kesin biçimde yerleşiktir.",
            establishedEvidenceEn = "Hazard for PKU patients and digestive breakdown products are firmly established.",
            uncertainOrMissingDataTr = "Çok yüksek olmayan günlük diyet maruziyetlerinin uzun vadeli etkilerine dair epidemiyolojik kanıtlar hâlâ sınırlı ve tartışmalıdır.",
            uncertainOrMissingDataEn = "Epidemiological evidence regarding long-term effects at typical dietary doses remains limited and debated.",
            contextNoteTr = "Kutu üzerindeki PKU uyarısı ve günlük toplam porsiyon sayısı değerlendirmede esastır.",
            contextNoteEn = "PKU label warning and total daily servings across diet drinks determine relevance."
        ),
        IngredientInfo(
            id = "acesulfame_k",
            inciName = "Acesulfame Potassium",
            commonNameTr = "Asesülfam K (E950)",
            commonNameEn = "Acesulfame Potassium (E950)",
            casNumber = "55589-62-3",
            ecNumber = "259-715-3",
            eCode = "E950",
            formula = "C₄H₄KNO₄S",
            categoryTr = "Yapay Tatlandırıcı",
            categoryEn = "Non-Nutritive Sweetener",
            propertiesTr = "Sıcaklığa dayanıklı kalorisiz tatlandırıcıdır; tadı dengelemek için sıklıkla aspartam veya sukraloz ile birlikte kullanılır.",
            propertiesEn = "Heat-stable zero-calorie sweetener often paired with aspartame or sucralose to mask aftertaste.",
            potentialEffectsTr = listOf(
                "Vücutta metabolize edilmeden idrarla atılır.",
                "Yapay tatlandırıcıların bağırsak mikrobiyotası ve iştah yanıtı üzerindeki etkileri araştırılmaktadır."
            ),
            potentialEffectsEn = listOf(
                "Excreted largely unchanged via urine without caloric metabolism.",
                "Potential subtle effects on gut microbiota and appetite regulation continue to be studied."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.LIMITED,
            establishedEvidenceTr = "Kabul edilebilir günlük alım sınırları içinde akut toksisitesinin düşük olduğu bilinmektedir.",
            establishedEvidenceEn = "Low acute toxicity within established ADI limits is recognized.",
            uncertainOrMissingDataTr = "Üründeki tam mg miktarı etikette yazmaz; tatlandırıcı karışımlarının uzun vadeli mikrobiyota etkileri net değildir.",
            uncertainOrMissingDataEn = "Exact milligram dose is absent from labels, and long-term microbiome effects remain uncertain.",
            contextNoteTr = "Diğer tatlandırıcılarla birlikte kümülatif günlük tüketim dikkate alınmalıdır.",
            contextNoteEn = "Evaluate alongside total daily intake from other artificially sweetened items."
        ),
        IngredientInfo(
            id = "sucralose",
            inciName = "Sucralose",
            commonNameTr = "Sukraloz (E955)",
            commonNameEn = "Sucralose (E955)",
            casNumber = "56038-13-2",
            ecNumber = "259-952-2",
            eCode = "E955",
            formula = "C₁₂H₁₉Cl₃O₈",
            categoryTr = "Yapay Tatlandırıcı",
            categoryEn = "Non-Nutritive Sweetener",
            propertiesTr = "Sakkarozdan türetilen, kalorisiz ve çok yoğun tatlılık sağlayan klorlu şeker türevidir.",
            propertiesEn = "Chlorinated sucrose derivative providing intense calorie-free sweetness.",
            potentialEffectsTr = listOf(
                "Normal içecek porsiyonlarında çoğunluğu emilmeden atılır.",
                "Yüksek ısıda fırınlandığında veya çok sık tüketimde mikrobiyota/metabolik etkileri üzerine çalışmalar devam etmektedir."
            ),
            potentialEffectsEn = listOf(
                "Mostly unabsorbed and excreted unchanged at typical beverage intakes.",
                "Thermal stability in high-heat baking and gut microbiota impacts are still under investigation."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.LIMITED,
            establishedEvidenceTr = "Soğuk içeceklerde ve izin verilen günlük alım aralıklarında kısa vadeli güvenlilik verileri yerleşiktir.",
            establishedEvidenceEn = "Short-term safety within ADI limits in cold beverages is well studied.",
            uncertainOrMissingDataTr = "Yüksek sıcaklıkta pişirilen ürünlerdeki bozunma davranışı ve uzun dönem metabolik etkiler konusunda veriler tam kesinleşmemiştir.",
            uncertainOrMissingDataEn = "Degradation at high baking temperatures and long-term metabolic impacts remain subjects of ongoing study.",
            contextNoteTr = "Soğuk içecek vs. yüksek ısıda pişirilmiş gıda bağlamı önemlidir.",
            contextNoteEn = "Cold drink consumption differs from high-temperature baked applications."
        ),
        IngredientInfo(
            id = "caffeine",
            inciName = "Caffeine",
            commonNameTr = "Kafein",
            commonNameEn = "Caffeine",
            casNumber = "58-08-2",
            ecNumber = "200-362-1",
            formula = "C₈H₁₀N₄O₂",
            categoryTr = "Doğal Uyarıcı / Aroma Bileşeni",
            categoryEn = "Stimulant / Flavoring",
            propertiesTr = "Kahve, çay, kakao ve kolalı/enerji içeceklerinde bulunan merkezi sinir sistemi uyarıcısı alkaloiddir.",
            propertiesEn = "Naturally occurring central nervous system stimulant alkaloid in coffee, tea, cola, and energy drinks.",
            potentialEffectsTr = listOf(
                "Yüksek dozlarda uyku bozukluğu, çarpıntı, huzursuzluk ve mide rahatsızlığına yol açabilir.",
                "Çocuklar, hamileler ve kafeine duyarlı kişilerde günlük eşik daha düşüktür."
            ),
            potentialEffectsEn = listOf(
                "Excessive intake can cause sleep disruption, jitteriness, palpitations, or stomach upset.",
                "Children, pregnant individuals, and caffeine-sensitive people have lower tolerance thresholds."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Kafeinin doz-yanıt ilişkisi, uyku üzerindeki etkisi ve yetişkin/hamile günlük sınırları güçlü kanıta dayanır.",
            establishedEvidenceEn = "Dose-response effects on alertness, sleep, and daily safe limits for adults/pregnancy are strongly established.",
            uncertainOrMissingDataTr = "Kola veya aromalı içeceklerde mg/kutu miktarı enerji içeceklerinin aksine her zaman ön yüzde yazmaz.",
            uncertainOrMissingDataEn = "Exact milligrams of caffeine are not always printed on standard soft drinks.",
            contextNoteTr = "Gün boyunca kahve, çay ve çikolatadan alınan toplam kafein miktarıyla birlikte değerlendirilmelidir.",
            contextNoteEn = "Consider total cumulative caffeine across coffee, tea, chocolate, and soft drinks."
        ),
        IngredientInfo(
            id = "msg",
            inciName = "Monosodium Glutamate",
            commonNameTr = "Monosodyum Glutamat (MSG / E621)",
            commonNameEn = "Monosodium Glutamate (E621)",
            casNumber = "142-47-2",
            ecNumber = "205-538-1",
            eCode = "E621",
            formula = "C₅H₈NNaO₄",
            categoryTr = "Lezzet Artırıcı (Umami)",
            categoryEn = "Flavor Enhancer (Umami)",
            propertiesTr = "Cips, hazır çorba, bulyon ve soslarda umami lezzetini güçlendirmek için kullanılan glutamik asit sodyum tuzudur.",
            propertiesEn = "Sodium salt of glutamic acid used to enhance savory umami taste in snacks, soups, and sauces.",
            potentialEffectsTr = listOf(
                "Çok yüksek ve boş mideyle alınan dozlarda nadir hassas bireylerde geçici baş ağrısı veya kızarıklık bildirilmiştir.",
                "Toplam sodyum alımına katkıda bulunur."
            ),
            potentialEffectsEn = listOf(
                "Rare transient sensitivity (headache, flushing) reported after large doses on an empty stomach.",
                "Contributes to overall dietary sodium intake."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Glutamatın domates ve peynirdeki doğal glutamatla kimyasal olarak aynı olduğu ve gıda dozlarında düşük toksisite taşıdığı yerleşiktir.",
            establishedEvidenceEn = "Biochemical equivalence to naturally occurring glutamate and low toxicity at dietary levels are well established.",
            uncertainOrMissingDataTr = "Kişisel hassasiyet eşikleri bireyler arasında değişir; paketteki kesin E621 oranı ayrı yazmaz.",
            uncertainOrMissingDataEn = "Individual sensitivity thresholds vary and exact E621 percentage is not itemized.",
            contextNoteTr = "Yüksek tuzlu aşırı işlenmiş atıştırmalıklarda tek başına MSG'den ziyade toplam sodyum ve beslenme örüntüsü önemlidir.",
            contextNoteEn = "In salty snacks, total sodium and overall dietary pattern matter alongside flavor enhancers."
        ),
        IngredientInfo(
            id = "tartrazine",
            inciName = "Tartrazine",
            commonNameTr = "Tartrazin (E102)",
            commonNameEn = "Tartrazine (E102)",
            casNumber = "1934-21-0",
            ecNumber = "217-699-5",
            eCode = "E102",
            formula = "C₁₆H₉N₄Na₃O₉S₂",
            categoryTr = "Sentetik Sarı Gıda Boyası",
            categoryEn = "Synthetic Yellow Food Dye",
            propertiesTr = "Şekerleme, gazlı içecek, sos ve bazı atıştırmalıklara parlak sarı renk veren suda çözünür azo boyadır.",
            propertiesEn = "Water-soluble synthetic azo dye giving bright yellow color to candies, snacks, and drinks.",
            potentialEffectsTr = listOf(
                "Aspirin veya azo boya hassasiyeti olan nadir bireylerde kurdeşen veya hassasiyet tetikleyebilir.",
                "Bazı çocuklarda dikkat/aktivite düzeyi üzerindeki olası etkileri nedeniyle AB ülkelerinde özel etiket uyarısı taşır."
            ),
            potentialEffectsEn = listOf(
                "May trigger urticaria or intolerance in rare aspirin- or azo-sensitive individuals.",
                "Carries precautionary hyperactivity labeling in some regions when used in foods for children."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.LIMITED,
            establishedEvidenceTr = "Nadir bireysel duyarlılık vakaları ve kimyasal yapısı iyi tanımlanmıştır.",
            establishedEvidenceEn = "Rare hypersensitivity reactions and chemical identity are well documented.",
            uncertainOrMissingDataTr = "Çocuklarda davranış üzerindeki etki çalışmaları küçük alt gruplar dışında kesin nedensellik göstermemiştir; paketteki mg boya miktarı yazmaz.",
            uncertainOrMissingDataEn = "Behavioral studies in children remain inconclusive outside sensitive subgroups, and exact dye mg is omitted.",
            contextNoteTr = "Tüketim sıklığı ve kişisel alerji öyküsü değerlendirmede belirleyicidir.",
            contextNoteEn = "Intake frequency and personal allergy history determine relevance."
        ),
        IngredientInfo(
            id = "allura_red",
            inciName = "Allura Red AC",
            commonNameTr = "Allura Red AC (E129)",
            commonNameEn = "Allura Red AC (E129)",
            casNumber = "25956-17-6",
            ecNumber = "247-368-0",
            eCode = "E129",
            formula = "C₁₈H₁₄N₂Na₂O₈S₂",
            categoryTr = "Sentetik Kırmızı Gıda Boyası",
            categoryEn = "Synthetic Red Food Dye",
            propertiesTr = "Meyveli şekerleme, içecek ve tatlılarda kırmızı renk sağlamak için kullanılan sentetik azo renklendiricidir.",
            propertiesEn = "Synthetic red azo dye used in fruit-flavored candies, drinks, and desserts.",
            potentialEffectsTr = listOf(
                "Azo boyalara duyarlı kişilerde nadir alerjik tepkiler görülebilir.",
                "Çocuklardaki davranış ve bağırsak hassasiyeti üzerine tartışmalı veriler mevcuttur."
            ),
            potentialEffectsEn = listOf(
                "Rare sensitivity reactions possible in individuals sensitive to azo dyes.",
                "Debated and limited data exist regarding hyperactivity in children and gut sensitivity."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.LIMITED,
            establishedEvidenceTr = "Renklendirici olarak izin verilen günlük alım sınırları belirlenmiştir.",
            establishedEvidenceEn = "Acceptable daily intake limits have been set by food safety authorities.",
            uncertainOrMissingDataTr = "Gıdadaki kesin boya konsantrasyonu ve uzun dönem düşük doz etkileri konusunda belirsizlikler sürmektedir.",
            uncertainOrMissingDataEn = "Exact concentration in foods and long-term low-dose outcomes still carry uncertainties.",
            contextNoteTr = "Renklendirici varlığı ürünü otomatik olarak toksik yapmaz; özellikle çocuklarda tüketim sıklığı izlenebilir.",
            contextNoteEn = "Presence does not automatically mean acute toxicity; frequency of colorful ultra-processed foods matters."
        ),
        IngredientInfo(
            id = "guar_gum",
            inciName = "Guar Gum",
            commonNameTr = "Guar Gam (E412)",
            commonNameEn = "Guar Gum (E412)",
            casNumber = "9000-30-0",
            ecNumber = "232-536-8",
            eCode = "E412",
            formula = "Polisakkarit (Galaktomannan)",
            categoryTr = "Kıvam Artırıcı / Stabilizatör",
            categoryEn = "Thickener / Stabilizer",
            propertiesTr = "Guar fasulyesinden elde edilen, dondurma, sos, yoğurt ve unlu mamullerde kıvam ve doku sağlayan doğal çözünür liftir.",
            propertiesEn = "Natural soluble fiber from guar beans used to thicken sauces, dairy, ice cream, and baked goods.",
            potentialEffectsTr = listOf(
                "Normal gıda miktarlarında iyi tolere edilir.",
                "Yüksek miktarlarda hassas sindirim sistemine sahip kişilerde geçici gaz veya şişkinlik yapabilir."
            ),
            potentialEffectsEn = listOf(
                "Well tolerated in normal food amounts.",
                "Large amounts may cause mild temporary bloating or gas in sensitive digestion."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Bitkisel çözünür lif olarak gıda güvenliliği profili yerleşiktir.",
            establishedEvidenceEn = "Safety profile as a plant-derived soluble fiber thickener is well established.",
            uncertainOrMissingDataTr = "Üründeki tam lif yüzdesi ayrı belirtilmez.",
            uncertainOrMissingDataEn = "Exact thickener percentage is not itemized separately.",
            contextNoteTr = "Kıvam artırıcı olarak genellikle %0.1-%1 aralığında düşük oranlarda kullanılır.",
            contextNoteEn = "Typically used at very low percentages (0.1%-1%) solely for texture."
        ),
        IngredientInfo(
            id = "lecithin",
            inciName = "Lecithin",
            commonNameTr = "Lesitin / Soya-Ayçiçek Lesitini (E322)",
            commonNameEn = "Lecithin (E322)",
            casNumber = "8002-43-5",
            ecNumber = "232-307-2",
            eCode = "E322",
            formula = "Fosfolipit Karışımı",
            categoryTr = "Emülgatör",
            categoryEn = "Emulsifier",
            propertiesTr = "Çikolata, bisküvi, margarin ve bazı kozmetiklerde yağ ile suyun homojen karışmasını sağlayan doğal fosfolipit karışımıdır.",
            propertiesEn = "Natural phospholipid mixture allowing oil and water to blend smoothly in chocolates, biscuits, and creams.",
            potentialEffectsTr = listOf(
                "Genel popülasyonda güvenli ve besinsel fosfolipit kaynağı olarak iyi tolere edilir.",
                "Soya kaynaklı ise soya alerjisi olan bireyler için kaynak beyanı önem taşır."
            ),
            potentialEffectsEn = listOf(
                "Well tolerated across the general population as a dietary phospholipid.",
                "When derived from soy, allergen labeling matters for soy-allergic individuals."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL, ExposureRoute.DERMAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Gıda emülgatörü ve kozmetik bileşeni olarak güvenliliği yerleşiktir.",
            establishedEvidenceEn = "Safety as a food emulsifier and cosmetic conditioning agent is well established.",
            uncertainOrMissingDataTr = "Lesitin sadece 'E322' yazılmışsa ayçiçeği mi soya mı olduğu ayrıca kontrol edilmelidir.",
            uncertainOrMissingDataEn = "Botanical source (soy vs. sunflower) matters for allergy checks if not explicitly stated.",
            contextNoteTr = "Alerjen uyarısı dışında genel sağlık açısından düşük risk profiline sahiptir.",
            contextNoteEn = "Low general risk profile aside from source-specific allergen considerations."
        ),
        IngredientInfo(
            id = "ascorbic_acid",
            inciName = "Ascorbic Acid",
            commonNameTr = "Askorbik Asit / C Vitamini (E300)",
            commonNameEn = "Ascorbic Acid / Vitamin C (E300)",
            casNumber = "50-81-7",
            ecNumber = "200-066-2",
            eCode = "E300",
            formula = "C₆H₈O₆",
            categoryTr = "Antioksidan / Vitamin",
            categoryEn = "Antioxidant / Vitamin",
            propertiesTr = "Meyve suları, işlenmiş gıdalar ve cilt serumlarında oksidasyonu (bozulma/kararmayı) önleyen suda çözünen C vitaminidir.",
            propertiesEn = "Water-soluble vitamin C used to prevent oxidation and browning in foods and brighten/stabilize skincare.",
            potentialEffectsTr = listOf(
                "Gıda antioksidanı olarak güvenle kullanılır.",
                "Çok yüksek asidik C vitamini serumlarında hassas ciltte hafif karıncalanma yapabilir."
            ),
            potentialEffectsEn = listOf(
                "Safe food antioxidant and essential dietary vitamin.",
                "Low-pH concentrated topical vitamin C serums may mildly tingle on reactive skin."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL, ExposureRoute.DERMAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Temel besin öğesi ve antioksidan katkı maddesi olarak güvenlilik verileri kesindir.",
            establishedEvidenceEn = "Safety as an essential nutrient and antioxidant additive is firmly established.",
            uncertainOrMissingDataTr = "Gıda etiketinde yalnızca 'E300' olarak geçtiğinde porsiyon başına aktif vitamin C katkısı her zaman belirtilmez.",
            uncertainOrMissingDataEn = "When listed solely as antioxidant E300, active vitamin contribution may not be quantified.",
            contextNoteTr = "İşlenmiş etlerde E250 ile birlikte kullanıldığında istenmeyen nitrosamin oluşumunu azaltmaya yardımcı olur.",
            contextNoteEn = "In cured foods paired with E250, helps inhibit unwanted nitrosamine formation."
        ),
        IngredientInfo(
            id = "mono_diglycerides",
            inciName = "Mono- and Diglycerides of Fatty Acids",
            commonNameTr = "Yağ Asitlerinin Mono- ve Digliseritleri (E471)",
            commonNameEn = "Mono- and Diglycerides of Fatty Acids (E471)",
            casNumber = "Karışım",
            eCode = "E471",
            formula = "Gliserol Ester Karışımı",
            categoryTr = "Emülgatör",
            categoryEn = "Emulsifier",
            propertiesTr = "Ekmek, kek, bisküvi ve dondurmada bayatlamayı geciktiren ve dokuyu yumuşatan yaygın emülgatördür.",
            propertiesEn = "Common food emulsifier used in bread, cakes, biscuits, and ice cream to keep texture soft.",
            potentialEffectsTr = listOf(
                "Vücutta normal diyet yağları gibi sindirilir.",
                "Aşırı işlenmiş gıdalardaki emülgatörlerin bağırsak bariyeri üzerindeki olası uzun dönem etkileri araştırılmaktadır."
            ),
            potentialEffectsEn = listOf(
                "Digested in the body similarly to normal dietary fats.",
                "Long-term effects of high-intake food emulsifiers on gut barrier health remain an active research topic."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.LIMITED,
            establishedEvidenceTr = "Normal diyet yağlarıyla benzer sindirim yolu yerleşik bilgidir.",
            establishedEvidenceEn = "Metabolism via standard dietary lipid digestion is well established.",
            uncertainOrMissingDataTr = "Bitkisel/hayvansal yağ kaynağı ve tam kullanım oranı etikette genellikle belirtilmez; mikrobiyota araştırmaları sürmektedir.",
            uncertainOrMissingDataEn = "Plant vs. animal fat origin and exact percentage are rarely stated; microbiome studies are ongoing.",
            contextNoteTr = "Beslenme tercihi (vegan/helal) açısından yağ kaynağı üretici bilgisine bağlıdır.",
            contextNoteEn = "Dietary source verification (plant vs. animal) depends on manufacturer disclosure."
        ),
        IngredientInfo(
            id = "flavorings",
            inciName = "Aroma / Flavorings",
            commonNameTr = "Aroma Vericiler",
            commonNameEn = "Flavorings / Natural & Artificial Flavors",
            casNumber = "Karışım (Değişken)",
            formula = "Çoklu Aroma Bileşiği",
            categoryTr = "Tat / Koku Verici",
            categoryEn = "Flavoring Agent",
            propertiesTr = "Gıda, içecek ve diş macunlarına tat/koku kazandırmak için eklenen doğal veya doğala özdeş aroma karışımıdır.",
            propertiesEn = "Blend of volatile taste and scent compounds added to foods, beverages, and oral-care products.",
            potentialEffectsTr = listOf(
                "Çok düşük oranlarda kullanılır; ancak hassas bireylerde nadir alerjen/nane/tarçın kaynaklı tahriş görülebilir."
            ),
            potentialEffectsEn = listOf(
                "Used at very low levels, though specific mint/spice extracts can irritate sensitive individuals."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL, ExposureRoute.INHALATION),
            evidenceLevel = EvidenceLevel.INSUFFICIENT,
            establishedEvidenceTr = "Gıda aromalarının çok düşük ppm düzeylerinde tatlandırma amacıyla kullanıldığı bilinmektedir.",
            establishedEvidenceEn = "Flavorings are typically formulated at low ppm levels for taste.",
            uncertainOrMissingDataTr = "'Aroma verici' genel bir şemsiye ifadedir; alt kimyasal bileşenleri ve taşıyıcı çözücüleri etikette açıklanmaz.",
            uncertainOrMissingDataEn = "Because 'Flavorings' is an umbrella label, individual aromatic molecules and carriers are undisclosed.",
            contextNoteTr = "Tek başına zararlı anlamına gelmez; ancak içerik şeffaflığı açısından bilgi boşluğu bırakır.",
            contextNoteEn = "Does not automatically indicate hazard, but leaves an ingredient-level transparency gap."
        ),
        IngredientInfo(
            id = "hfcs",
            inciName = "High Fructose Corn Syrup",
            commonNameTr = "Fruktoz-Glikoz Şurubu / Mısır Şurubu",
            commonNameEn = "Fructose-Glucose Syrup / HFCS",
            casNumber = "8029-43-4",
            formula = "C₆H₁₂O₆ (Karışım)",
            categoryTr = "Tatlandırıcı Şeker Şurubu",
            categoryEn = "Caloric Sweetener",
            propertiesTr = "Gazlı içecekler, kekler ve paketli soslarda kullanılan sıvı fruktoz ve glikoz karışımı tatlandırıcıdır.",
            propertiesEn = "Liquid blend of fructose and glucose sugars used to sweeten beverages, baked goods, and sauces.",
            potentialEffectsTr = listOf(
                "Yüksek miktarda ve sık serbest şeker tüketimi metabolik yük, kan şekeri dalgalanması ve diş çürüğü riskini artırabilir."
            ),
            potentialEffectsEn = listOf(
                "Frequent high intake of free sugars increases metabolic load and dental caries risk."
            ),
            exposureRoutes = listOf(ExposureRoute.ORAL),
            evidenceLevel = EvidenceLevel.ESTABLISHED,
            establishedEvidenceTr = "Serbest şekerlerin aşırı tüketiminin metabolik ve diş sağlığı üzerindeki etkileri güçlü kanıta dayanır.",
            establishedEvidenceEn = "Metabolic and dental impacts of excess free-sugar consumption are strongly established.",
            uncertainOrMissingDataTr = "Fruktoz/glikoz oranı (%42 vs %55) etikette her zaman sayısal olarak yazmaz.",
            uncertainOrMissingDataEn = "Exact fructose-to-glucose ratio is rarely disclosed numerically.",
            contextNoteTr = "Burada belirleyici olan porsiyon başı toplam şeker gramı ve günlük tüketim sıklığıdır.",
            contextNoteEn = "Total grams of sugar per serving and daily intake frequency determine actual impact."
        )
    )

    val demoProducts: List<ProductAnalysis> = listOf(
        ProductAnalysis(
            id = "demo_cleanser",
            productName = "Örnek Arındırıcı Yüz Temizleme Jeli",
            brandOrType = "Kozmetik / Durulanan Ürün",
            barcode = "8690001234567",
            category = ProductCategory.COSMETIC,
            analyzedAtLabel = "Örnek Kayıt • Bugün 10:15",
            timestampMillis = 1733652900000L,
            isDemoSample = true,
            sourceType = AnalysisSource.DEMO_SAMPLE,
            imageResId = R.drawable.img_sample_cleanser,
            rawIngredientsText = "Aqua, Glycerin, Cocamidopropyl Betaine, Sodium Laureth Sulfate, Niacinamide, Panthenol, Salicylic Acid, Phenoxyethanol, Citric Acid, Parfum, Limonene",
            ingredients = findIngredientsByIds(
                listOf("aqua", "glycerin", "cocamidopropyl_betaine", "sles", "niacinamide", "panthenol", "salicylic_acid", "phenoxyethanol", "citric_acid", "parfum", "limonene")
            ),
            unrecognizedTokens = emptyList(),
            missingInfoTr = listOf(
                "Bileşenlerin gerçek yüzde (%) konsantrasyonları etikette açıklanmamıştır.",
                "'Parfum' başlığı altındaki koku alt bileşenlerinin tam listesi paylaşılmamıştır.",
                "Ürünün nihai pH değeri (Salisilik Asit etkinliği için kritik) etikette yer almamaktadır."
            ),
            missingInfoEn = listOf(
                "Exact ingredient percentages (%) are not disclosed on the label.",
                "Full breakdown of fragrance sub-components under 'Parfum' is undisclosed.",
                "Final formulation pH is not stated."
            ),
            summaryTr = "Bu örnek gösterim analizi, 11 bileşenden oluşan durulanan bir yüz temizleme jelini inceler. Durulanan ürün olması cilt temas süresini kısaltır; gerçek etki konsantrasyon ve kullanım sıklığına bağlıdır.",
            summaryEn = "This demonstration analysis examines an 11-ingredient rinse-off facial cleanser. Rinse-off use shortens dermal contact time; real effect depends on concentration and frequency."
        ),
        ProductAnalysis(
            id = "demo_cola_beverage",
            productName = "Örnek Şekersiz Gazlı İçecek",
            brandOrType = "Yiyecek & İçecek / Alkolsüz İçecek",
            barcode = "8690005551122",
            category = ProductCategory.FOOD_BEVERAGE,
            analyzedAtLabel = "Örnek Kayıt • Bugün 09:30",
            timestampMillis = 1733650200000L,
            isDemoSample = true,
            sourceType = AnalysisSource.DEMO_SAMPLE,
            imageResId = null,
            rawIngredientsText = "Aqua, E150d, E338, Aspartame, Acesulfame K, Caffeine, E211, E330, Aroma",
            ingredients = findIngredientsByIds(
                listOf("aqua", "caramel_iv", "phosphoric_acid", "aspartame", "acesulfame_k", "caffeine", "sodium_benzoate", "citric_acid", "flavorings")
            ),
            unrecognizedTokens = emptyList(),
            missingInfoTr = listOf(
                "Tatlandırıcıların (E951, E950) ve kafeinin kutu başına kesin mg miktarları etikette yer almamaktadır.",
                "'Aroma vericiler' altındaki tekil bileşenler genel başlık altında gizlidir.",
                "İçeceğin kesin pH değeri (diş minesi teması için önemli) yazmamaktadır."
            ),
            missingInfoEn = listOf(
                "Exact milligram amounts of sweeteners (E951, E950) and caffeine per can are not printed.",
                "Individual compounds under 'Flavorings' are undisclosed.",
                "Final beverage pH is not shown on the label."
            ),
            summaryTr = "Bu örnek gösterim analizi, gazlı bir içeceğin asitlik düzenleyici (E338, E330), renklendirici (E150d), tatlandırıcı (E951, E950) ve koruyucu (E211) bileşenlerini inceler. Etkisi porsiyon miktarına, tüketim sıklığına ve bireysel PKU/kafein duyarlılığına bağlıdır.",
            summaryEn = "This demonstration entry inspects acidity regulators (E338, E330), caramel color (E150d), sweeteners (E951, E950), and preservative (E211) in a soda beverage. Impact depends on intake frequency and personal PKU/caffeine sensitivity."
        ),
        ProductAnalysis(
            id = "demo_packaged_snack",
            productName = "Örnek Meyveli Paketli Atıştırmalık",
            brandOrType = "Yiyecek & İçecek / Paketli Gıda",
            barcode = "8690004442233",
            category = ProductCategory.FOOD_BEVERAGE,
            analyzedAtLabel = "Örnek Kayıt • Dün 19:10",
            timestampMillis = 1733598600000L,
            isDemoSample = true,
            sourceType = AnalysisSource.DEMO_SAMPLE,
            imageResId = null,
            rawIngredientsText = "Fruktoz Şurubu, E471, E322, E412, E330, E202, E102, E129, Aroma",
            ingredients = findIngredientsByIds(
                listOf("hfcs", "mono_diglycerides", "lecithin", "guar_gum", "citric_acid", "potassium_sorbate", "tartrazine", "allura_red", "flavorings")
            ),
            unrecognizedTokens = listOf("Buğday Unu", "Bitkisel Yağ"),
            missingInfoTr = listOf(
                "Gıda boyalarının (E102, E129) ve koruyucu E202'nin ürün içindeki kesin oranları etikette yazmaz.",
                "E471 ve E322 bileşenlerinin bitkisel veya hayvansal/soya kaynağı üretici beyanına bağlıdır.",
                "Toplam porsiyon sıklığı ve günlük diyet bağlamı bilinmemektedir."
            ),
            missingInfoEn = listOf(
                "Exact percentages of colorants (E102, E129) and E202 preservative are not listed.",
                "Origin of E471 and E322 requires manufacturer source disclosure.",
                "Portion frequency and overall diet context are unknown."
            ),
            summaryTr = "Bu örnek paketli atıştırmalık kaydı; şeker şurubu, emülgatörler (E471, E322), kıvam artırıcı (E412), koruyucu (E202) ve sentetik gıda boyalarını (E102, E129) içerir. Eşleşmeyen temel gıda ham maddeleri ayrıca listelenmiştir.",
            summaryEn = "This sample packaged snack entry reviews syrup sweetener, emulsifiers (E471, E322), thickener (E412), preservative (E202), and colorants (E102, E129)."
        ),
        ProductAnalysis(
            id = "demo_surface_cleaner",
            productName = "Örnek Çok Amaçlı Yüzey Temizleyici",
            brandOrType = "Ev Bakım / Sprey Temizleyici",
            barcode = "8690007654321",
            category = ProductCategory.HOUSEHOLD_CLEANER,
            analyzedAtLabel = "Örnek Kayıt • Dün 16:40",
            timestampMillis = 1733589600000L,
            isDemoSample = true,
            sourceType = AnalysisSource.DEMO_SAMPLE,
            imageResId = R.drawable.img_sample_detergent,
            rawIngredientsText = "Aqua, Laureth-7, Benzalkonium Chloride, Propylene Glycol, Citric Acid, Parfum, Limonene, Methylisothiazolinone",
            ingredients = findIngredientsByIds(
                listOf("aqua", "laureth_7", "benzalkonium_chloride", "propylene_glycol", "citric_acid", "parfum", "limonene", "methylisothiazolinone")
            ),
            unrecognizedTokens = listOf("Noniyonik Ek Yardımcı (<%5)"),
            missingInfoTr = listOf(
                "Temizlik ürünlerinde bileşenler genellikle kesin % yerine '<%5' gibi geniş aralıklarda bildirilir.",
                "Sprey başlığın oluşturduğu damlacık boyutu ve kapalı alan havalandırma düzeyi bilinmemektedir.",
                "Koku karışımının tam kimyasal profili etikette yer almamaktadır."
            ),
            missingInfoEn = listOf(
                "Household cleaners commonly report ingredients as broad bands (e.g., '<5%') rather than exact percentages.",
                "Spray droplet size and indoor room ventilation conditions are unknown.",
                "Exact fragrance composition is not disclosed."
            ),
            summaryTr = "Bu örnek gösterim kaydı, sprey formda bir ev temizleyicisinin yüzey aktif, biyosit ve koku bileşenlerini gösterir. Püskürtme sırasında solunum yolu ve el teması başlıca maruziyet yollarıdır.",
            summaryEn = "This demonstration entry illustrates surfactants, a quaternary disinfectant, and fragrance agents in a spray cleaner."
        ),
        ProductAnalysis(
            id = "demo_toothpaste",
            productName = "Örnek Günlük Florürlü Diş Macunu",
            brandOrType = "Kişisel Bakım / Ağız Hijyeni",
            barcode = "8690003338899",
            category = ProductCategory.PERSONAL_CARE,
            analyzedAtLabel = "Örnek Kayıt • 2 Gün Önce",
            timestampMillis = 1733480000000L,
            isDemoSample = true,
            sourceType = AnalysisSource.DEMO_SAMPLE,
            imageResId = null,
            rawIngredientsText = "Aqua, Glycerin, Sodium Fluoride, Sodium Lauryl Sulfate, Titanium Dioxide, Aroma",
            ingredients = findIngredientsByIds(
                listOf("aqua", "glycerin", "sodium_fluoride", "sls", "titanium_dioxide", "flavorings")
            ),
            unrecognizedTokens = listOf("Hydrated Silica"),
            missingInfoTr = listOf(
                "Florürün ppm düzeyi (ör. 1000 ppm vs 1450 ppm) bazen ön yüzde veya küçük puntoda yer alır; burada girilmemiştir.",
                "SLS yüzdesi ve aşındırıcı (RDA) değeri etiketlerde genellikle belirtilmez."
            ),
            missingInfoEn = listOf(
                "Exact fluoride ppm (e.g., 1000 vs 1450 ppm) is not specified in this raw list.",
                "SLS percentage and RDA abrasivity index are typically omitted."
            ),
            summaryTr = "Günlük ağız bakım ürünü örneği; florür (çürük önleyici), SLS (köpürtücü), gliserin ve pigment içerir. Fırçalama sonrası tükürülüp çalkalandığı için sistemik yutma maruziyeti düşüktür.",
            summaryEn = "Sample daily toothpaste combining fluoride, SLS surfactant, glycerin, and pigment. Because toothpaste is spat out, systemic oral exposure is limited."
        ),
        ProductAnalysis(
            id = "demo_barrier_cream",
            productName = "Örnek Günlük Bariyer Bakım Kremi",
            brandOrType = "Kişisel Bakım / Ciltte Kalan",
            barcode = "8690009988776",
            category = ProductCategory.PERSONAL_CARE,
            analyzedAtLabel = "Örnek Kayıt • 3 Gün Önce",
            timestampMillis = 1733400000000L,
            isDemoSample = true,
            sourceType = AnalysisSource.DEMO_SAMPLE,
            imageResId = null,
            rawIngredientsText = "Aqua, Glycerin, Niacinamide, Panthenol, Propylene Glycol, Titanium Dioxide, Sodium Benzoate, Phenoxyethanol, Citric Acid",
            ingredients = findIngredientsByIds(
                listOf("aqua", "glycerin", "niacinamide", "panthenol", "propylene_glycol", "titanium_dioxide", "sodium_benzoate", "phenoxyethanol", "citric_acid")
            ),
            unrecognizedTokens = emptyList(),
            missingInfoTr = listOf(
                "Ciltte kalan bir ürün olduğu için günlük uygulama miktarı kullanıcı alışkanlığına göre değişir.",
                "Titanyum Dioksit parçacık boyutu ve kaplama türü etikette belirtilmemiştir."
            ),
            missingInfoEn = listOf(
                "As a leave-on product, daily dose depends on applied amount and frequency.",
                "Titanium dioxide particle size and surface coating details are not specified."
            ),
            summaryTr = "Kokusuz örnek bakım kremi, nemlendirici ve bariyer destekleyici bileşenlerin yanı sıra iki koruyucu içerir. Ciltte kalan formülasyon olduğu için temas süresi durulanan ürünlere göre daha uzundur.",
            summaryEn = "This fragrance-free sample cream combines humectants, barrier vitamins, and two preservatives."
        )
    )

    fun findIngredientsByIds(ids: List<String>): List<IngredientInfo> =
        ids.mapNotNull { id -> ingredientCatalog.find { it.id == id } }

    fun findIngredientById(id: String): IngredientInfo? =
        ingredientCatalog.find { it.id == id }

    fun lookupDemoBarcode(barcode: String): ProductAnalysis? {
        val cleaned = barcode.trim()
        return demoProducts.firstOrNull { it.barcode == cleaned }
    }

    fun analyzeInput(
        productName: String,
        rawIngredients: String,
        barcode: String?,
        selectedCategory: ProductCategory?,
        imageUriString: String?,
        imageResId: Int?,
        sourceType: AnalysisSource,
        extraCatalog: List<IngredientInfo> = emptyList()
    ): ProductAnalysis {
        val tokens = rawIngredients
            .split(",", ";", "\n", "•", "(", ")")
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        val matched = mutableListOf<IngredientInfo>()
        val unmatched = mutableListOf<String>()

        tokens.forEach { token ->
            val found = matchToken(token, extraCatalog)
            if (found != null) {
                if (matched.none { it.id == found.id }) {
                    matched.add(found)
                }
            } else if (token.length >= 2) {
                unmatched.add(token)
            }
        }

        val finalName = productName.trim().ifEmpty {
            if (!barcode.isNullOrBlank()) "Barkodlu Ürün ($barcode)" else "Özel Manuel Ürün Analizi"
        }

        val now = System.currentTimeMillis()
        val timeText = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(now))

        val inferredCategory = selectedCategory ?: when {
            matched.any {
                it.id in setOf("sodium_hypochlorite", "benzalkonium_chloride", "laureth_7", "sodium_carbonate")
            } -> ProductCategory.HOUSEHOLD_CLEANER
            matched.any {
                it.id in setOf("aspartame", "acesulfame_k", "sucralose", "phosphoric_acid", "caramel_iv", "caffeine", "msg", "tartrazine", "allura_red", "sodium_nitrite", "potassium_sorbate", "guar_gum", "lecithin", "mono_diglycerides", "hfcs")
            } -> ProductCategory.FOOD_BEVERAGE
            matched.any { it.id == "sodium_fluoride" || it.id == "sls" } -> ProductCategory.PERSONAL_CARE
            else -> ProductCategory.COSMETIC
        }

        val brandOrTypeLabel = when (inferredCategory) {
            ProductCategory.FOOD_BEVERAGE -> "Yiyecek & İçecek (Manuel Analiz)"
            ProductCategory.HOUSEHOLD_CLEANER -> "Ev Temizliği (Manuel Analiz)"
            ProductCategory.PERSONAL_CARE -> "Kişisel Bakım (Manuel Analiz)"
            ProductCategory.COSMETIC -> "Kozmetik (Manuel Analiz)"
        }

        val missingTr = buildList {
            add("Bileşenlerin gerçek konsantrasyon (%) veya porsiyon başına mg miktarları girilen metinde yer almamaktadır.")
            add("Kullanım koşulları (tüketim sıklığı, pişirme, durulama veya havalandırma) otomatik doğrulanmamıştır.")
            if (unmatched.isNotEmpty()) {
                add("${unmatched.size} adet terim yerel prototip veritabanıyla eşleştirilemedi (yetersiz veri).")
            }
        }
        val missingEn = buildList {
            add("Exact percentage (%) or per-serving milligram amounts are not available from the entered text.")
            add("Usage conditions (intake frequency, cooking, rinse-off, or ventilation) were not automatically verified.")
            if (unmatched.isNotEmpty()) {
                add("${unmatched.size} term(s) could not be matched in the local prototype dictionary (insufficient data).")
            }
        }

        val summaryTr = buildString {
            append("Girilen ${tokens.size} terimden ${matched.size} bileşen yerel referans kataloğu ile eşleştirildi.")
            if (unmatched.isNotEmpty()) {
                append(" ${unmatched.size} terim için yeterli veri bulunamadı.")
            }
            append(" Bu analiz prototip düzeyindedir; kesin risk kararı yerine bilgilendirme sunar.")
        }

        val summaryEn = buildString {
            append("Matched ${matched.size} out of ${tokens.size} entered terms against the local prototype reference catalog.")
            if (unmatched.isNotEmpty()) {
                append(" ${unmatched.size} term(s) had insufficient reference data.")
            }
            append(" This is an educational prototype summary, not a definitive risk verdict.")
        }

        return ProductAnalysis(
            id = "custom_$now",
            productName = finalName,
            brandOrType = brandOrTypeLabel,
            barcode = barcode?.takeIf { it.isNotBlank() },
            category = inferredCategory,
            analyzedAtLabel = "Bugün $timeText",
            timestampMillis = now,
            isDemoSample = true,
            sourceType = sourceType,
            imageResId = imageResId,
            imageUriString = imageUriString,
            rawIngredientsText = rawIngredients,
            ingredients = matched,
            unrecognizedTokens = unmatched,
            missingInfoTr = missingTr,
            missingInfoEn = missingEn,
            summaryTr = summaryTr,
            summaryEn = summaryEn
        )
    }

    fun normalizeText(input: String): String =
        input.lowercase(Locale.ROOT)
            .replace("ı", "i")
            .replace("ş", "s")
            .replace("ğ", "g")
            .replace("ü", "u")
            .replace("ö", "o")
            .replace("ç", "c")
            .replace(Regex("\\s+"), " ")
            .trim()

    fun searchIngredients(
        query: String,
        extraCatalog: List<IngredientInfo> = emptyList()
    ): List<IngredientInfo> {
        val norm = normalizeText(query)
        if (norm.isEmpty()) return emptyList()
        val compact = norm.replace(" ", "").replace("-", "")
        val combined = ingredientCatalog + extraCatalog

        return combined.filter { item ->
            normalizeText(item.inciName).contains(norm) ||
                normalizeText(item.commonNameTr).contains(norm) ||
                normalizeText(item.commonNameEn).contains(norm) ||
                normalizeText(item.categoryTr).contains(norm) ||
                normalizeText(item.categoryEn).contains(norm) ||
                item.casNumber.lowercase(Locale.ROOT).contains(norm) ||
                (item.eCode?.lowercase(Locale.ROOT)?.contains(compact) == true)
        }
    }

    fun searchProducts(query: String, products: List<ProductAnalysis>): List<ProductAnalysis> {
        val norm = normalizeText(query)
        if (norm.isEmpty()) return products
        val compact = norm.replace(" ", "").replace("-", "")

        return products.filter { product ->
            normalizeText(product.productName).contains(norm) ||
                normalizeText(product.brandOrType).contains(norm) ||
                (product.barcode?.contains(compact) == true) ||
                normalizeText(product.rawIngredientsText).contains(norm) ||
                product.ingredients.any { ing ->
                    normalizeText(ing.inciName).contains(norm) ||
                        normalizeText(ing.commonNameTr).contains(norm) ||
                        (ing.eCode?.lowercase(Locale.ROOT)?.contains(compact) == true)
                }
        }
    }

    private fun matchToken(
        token: String,
        extraCatalog: List<IngredientInfo> = emptyList()
    ): IngredientInfo? {
        val norm = normalizeText(token)
        val compactCode = norm.replace(" ", "").replace("-", "")

        val synonyms = mapOf(
            // Water & Cosmetic
            "water" to "aqua",
            "su" to "aqua",
            "saf su" to "aqua",
            "aqua" to "aqua",
            "icme suyu" to "aqua",
            "glycerin" to "glycerin",
            "glycerol" to "glycerin",
            "gliserin" to "glycerin",
            "e422" to "glycerin",
            "sles" to "sles",
            "sodium laureth sulfate" to "sles",
            "sodyum lauret sulfat" to "sles",
            "sls" to "sls",
            "sodium lauryl sulfate" to "sls",
            "sodyum lauril sulfat" to "sls",
            "cocamidopropyl betaine" to "cocamidopropyl_betaine",
            "kokamidopropil betain" to "cocamidopropyl_betaine",
            "niacinamide" to "niacinamide",
            "niasinamid" to "niacinamide",
            "vitamin b3" to "niacinamide",
            "b3 vitamini" to "niacinamide",
            "panthenol" to "panthenol",
            "pantenol" to "panthenol",
            "provitamin b5" to "panthenol",
            "salicylic acid" to "salicylic_acid",
            "salisilik asit" to "salicylic_acid",
            "sodium fluoride" to "sodium_fluoride",
            "sodyum florur" to "sodium_fluoride",
            "florur" to "sodium_fluoride",
            "phenoxyethanol" to "phenoxyethanol",
            "fenoksietanol" to "phenoxyethanol",
            "parfum" to "parfum",
            "fragrance" to "parfum",
            "parfum / fragrance" to "parfum",
            "koku" to "parfum",
            "limonene" to "limonene",
            "d-limonene" to "limonene",
            "limonen" to "limonene",
            "linalool" to "linalool",
            "methylisothiazolinone" to "methylisothiazolinone",
            "metilizotiyazolinon" to "methylisothiazolinone",
            "mit" to "methylisothiazolinone",
            "titanium dioxide" to "titanium_dioxide",
            "titanyum dioksit" to "titanium_dioxide",
            "e171" to "titanium_dioxide",
            // Household cleaning
            "benzalkonium chloride" to "benzalkonium_chloride",
            "benzalkonyum klorur" to "benzalkonium_chloride",
            "laureth-7" to "laureth_7",
            "lauret-7" to "laureth_7",
            "laureth7" to "laureth_7",
            "propylene glycol" to "propylene_glycol",
            "propilen glikol" to "propylene_glycol",
            "e1520" to "propylene_glycol",
            "sodium hypochlorite" to "sodium_hypochlorite",
            "sodyum hipoklorit" to "sodium_hypochlorite",
            "camasir suyu" to "sodium_hypochlorite",
            "sodium carbonate" to "sodium_carbonate",
            "sodyum karbonat" to "sodium_carbonate",
            "camasir sodasi" to "sodium_carbonate",
            "e500" to "sodium_carbonate",
            // Food & Beverage
            "citric acid" to "citric_acid",
            "sitrik asit" to "citric_acid",
            "limon tuzu" to "citric_acid",
            "e330" to "citric_acid",
            "sodium benzoate" to "sodium_benzoate",
            "sodyum benzoat" to "sodium_benzoate",
            "e211" to "sodium_benzoate",
            "potassium sorbate" to "potassium_sorbate",
            "potasyum sorbat" to "potassium_sorbate",
            "e202" to "potassium_sorbate",
            "sodium nitrite" to "sodium_nitrite",
            "sodyum nitrit" to "sodium_nitrite",
            "e250" to "sodium_nitrite",
            "phosphoric acid" to "phosphoric_acid",
            "fosforik asit" to "phosphoric_acid",
            "e338" to "phosphoric_acid",
            "caramel iv" to "caramel_iv",
            "amonyum sulfit karamel" to "caramel_iv",
            "karamel" to "caramel_iv",
            "e150d" to "caramel_iv",
            "aspartame" to "aspartame",
            "aspartam" to "aspartame",
            "e951" to "aspartame",
            "acesulfame potassium" to "acesulfame_k",
            "acesulfame k" to "acesulfame_k",
            "asesulfam k" to "acesulfame_k",
            "asesulfam potasyum" to "acesulfame_k",
            "e950" to "acesulfame_k",
            "sucralose" to "sucralose",
            "sukraloz" to "sucralose",
            "e955" to "sucralose",
            "caffeine" to "caffeine",
            "kafein" to "caffeine",
            "monosodium glutamate" to "msg",
            "monosodyum glutamat" to "msg",
            "msg" to "msg",
            "e621" to "msg",
            "tartrazine" to "tartrazine",
            "tartrazin" to "tartrazine",
            "e102" to "tartrazine",
            "allura red" to "allura_red",
            "allura red ac" to "allura_red",
            "e129" to "allura_red",
            "guar gum" to "guar_gum",
            "guar gam" to "guar_gum",
            "e412" to "guar_gum",
            "lecithin" to "lecithin",
            "lesitin" to "lecithin",
            "soya lesitini" to "lecithin",
            "aycicek lesitini" to "lecithin",
            "e322" to "lecithin",
            "ascorbic acid" to "ascorbic_acid",
            "askorbik asit" to "ascorbic_acid",
            "c vitamini" to "ascorbic_acid",
            "vitamin c" to "ascorbic_acid",
            "e300" to "ascorbic_acid",
            "mono and diglycerides" to "mono_diglycerides",
            "mono ve digliseritler" to "mono_diglycerides",
            "e471" to "mono_diglycerides",
            "aroma" to "flavorings",
            "aroma verici" to "flavorings",
            "aroma vericiler" to "flavorings",
            "flavoring" to "flavorings",
            "flavorings" to "flavorings",
            "natural flavors" to "flavorings",
            "high fructose corn syrup" to "hfcs",
            "fruktoz surubu" to "hfcs",
            "fruktoz-glikoz surubu" to "hfcs",
            "misir surubu" to "hfcs",
            "glikoz surubu" to "hfcs",
            "hfcs" to "hfcs"
        )

        synonyms[norm]?.let { return findIngredientById(it) }
        synonyms[compactCode]?.let { return findIngredientById(it) }

        val combined = ingredientCatalog + extraCatalog
        return combined.firstOrNull { item ->
            normalizeText(item.inciName) == norm ||
                normalizeText(item.commonNameTr) == norm ||
                normalizeText(item.commonNameEn) == norm ||
                item.casNumber == norm ||
                item.eCode?.lowercase(Locale.ROOT) == compactCode ||
                (normalizeText(item.inciName).contains(norm) && norm.length >= 4)
        }
    }
}
