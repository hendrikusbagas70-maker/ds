package com.example.data

import com.example.model.AcBrand
import com.example.model.AcComponent
import com.example.model.AcSymptom
import com.example.model.AcSystemType
import com.example.model.BrandErrorCode
import com.example.model.BrandPartInfo
import com.example.model.ComponentVisualType
import com.example.model.ManualBook
import com.example.model.ManualStep
import com.example.model.RepairActionType
import com.example.model.SymptomCategory

object AcKnowledgeBase {

  val symptoms: List<AcSymptom> =
    listOf(
      AcSymptom(
        id = "sym_not_cold",
        title = "AC nyala tapi angin tidak dingin",
        description = "Blower indoor berhembus normal, namun udara terasa seperti kipas angin biasa.",
        category = SymptomCategory.COOLING,
      ),
      AcSymptom(
        id = "sym_weak_airflow",
        title = "Hembusan angin indoor sangat pelan",
        description = "Meski mode fan sudah diatur High/Turbo, udara yang keluar tertahan.",
        category = SymptomCategory.COOLING,
      ),
      AcSymptom(
        id = "sym_hot_pipe",
        title = "Pipa besar outdoor terasa hangat / kering",
        description = "Pipa hisap (ukuran 3/8 atau 1/2 inci) di unit outdoor tidak berembun dingin.",
        category = SymptomCategory.COOLING,
      ),
      AcSymptom(
        id = "sym_water_drip",
        title = "Air menetes / bocor di unit indoor",
        description = "Air menetes dari casing bawah indoor, talang air penuh, atau merembes ke dinding.",
        category = SymptomCategory.WATER_ICE,
      ),
      AcSymptom(
        id = "sym_frost_ice",
        title = "Muncul bunga es di kisi / pipa AC",
        description = "Evaporator indoor atau pipa kecil outdoor membeku tertutup lapisan es putih.",
        category = SymptomCategory.WATER_ICE,
      ),
      AcSymptom(
        id = "sym_noisy_indoor",
        title = "Suara berisik / berdecit di indoor",
        description = "Terdengar bunyi dengung, gemuruh angin tidak rata, atau decitan bearing.",
        category = SymptomCategory.SOUND_VIBRATION,
      ),
      AcSymptom(
        id = "sym_noisy_outdoor",
        title = "Outdoor bergetar keras / dengung berat",
        description = "Unit luar berdengung beberapa detik lalu mati, atau kipas bergetar kasar.",
        category = SymptomCategory.SOUND_VIBRATION,
      ),
      AcSymptom(
        id = "sym_outdoor_off",
        title = "Outdoor & kompresor mati total",
        description = "Indoor menyala normal, tetapi kipas dan kompresor di unit luar tidak berputar.",
        category = SymptomCategory.POWER_ERROR,
      ),
      AcSymptom(
        id = "sym_mcb_trip",
        title = "MCB / listrik rumah jeglek saat AC hidup",
        description = "Listrik langsung turun sesaat setelah AC dinyalakan atau saat kompresor start.",
        category = SymptomCategory.POWER_ERROR,
      ),
      AcSymptom(
        id = "sym_blink_timer",
        title = "Lampu indikator / timer berkedip & mati",
        description = "LED Power atau Timer berkedip terus menerus atau muncul kode error di layar.",
        category = SymptomCategory.POWER_ERROR,
      ),
      AcSymptom(
        id = "sym_auto_off",
        title = "AC cepat mati-hidup sendiri (cut-off)",
        description = "Kompresor dingin sebentar lalu berhenti mendadak sebelum suhu ruang tercapai.",
        category = SymptomCategory.POWER_ERROR,
      ),
      AcSymptom(
        id = "sym_remote_dead",
        title = "Remote tidak direspons oleh indoor",
        description = "Baterai remote baru tetapi unit indoor tidak bunyi 'bip' saat ditekan.",
        category = SymptomCategory.POWER_ERROR,
      ),
      AcSymptom(
        id = "sym_bad_odor",
        title = "Angin AC bau apek, asam, atau gosong",
        description = "Tercium aroma lembab jamur atau bau plastik/kabel panas dari kisi indoor.",
        category = SymptomCategory.AIR_ODOR,
      ),
      AcSymptom(
        id = "sym_swing_stuck",
        title = "Daun swing macet / tidak bergerak",
        description = "Kisi pengarah angin atas-bawah diam saja atau berbunyi 'krek-krek'.",
        category = SymptomCategory.COOLING,
      ),
    )

  val components: List<AcComponent> =
    listOf(
      AcComponent(
        id = "comp_capacitor",
        name = "Kapasitor Kompresor & Fan Outdoor",
        unitLocation = "Unit Outdoor",
        actionType = RepairActionType.REPLACE,
        visualType = ComponentVisualType.PHOTO_CAPACITOR,
        summary =
          "Komponen penyimpan daya kejut awal agar kompresor dan motor kipas outdoor AC Non-Inverter bisa berputar normal.",
        repairVsReplaceGuide =
          "TIDAK BISA DIPERBAIKI — wajib diganti baru jika fisik bodi kapasitor menggembung, bocor oli, atau nilai mikrofarad (µF) turun >15% dari label.",
        difficulty = "Menengah (Wajib matikan MCB)",
        estimatedTime = "20–30 menit",
        toolsNeeded = listOf("Obeng plus (+)", "Multimeter / Capacitance Meter", "Tang lancip", "Tang ampere"),
        safetyWarning =
          "Wajib putuskan MCB utama dan buang sisa muatan listrik kapasitor dengan obeng berisolasi sebelum menyentuh terminal!",
        symptomWeights =
          mapOf(
            "sym_outdoor_off" to 40,
            "sym_not_cold" to 25,
            "sym_noisy_outdoor" to 35,
            "sym_auto_off" to 25,
            "sym_mcb_trip" to 15,
            "sym_hot_pipe" to 20,
          ),
        nonInverterPrimary = true,
        brandParts =
          listOf(
            BrandPartInfo(AcBrand.DAIKIN, "CAP-DK-25UF / 30UF 450V", "Daikin Standar FTC/STC", "0.5–1 PK: 20–25 µF | 1.5–2 PK: 35–45 µF"),
            BrandPartInfo(AcBrand.PANASONIC, "CAP-PN-20UF / 25UF", "Panasonic Non-Inverter YN/LN", "Kapasitor tabung 2 pin 450VAC + Fan 1.5–2 µF"),
            BrandPartInfo(AcBrand.LG, "EAG6490 / Dual 25+2.5 µF", "LG Hercules / Standar", "Dual run 3 pin (C - HERM - FAN) 450VAC"),
            BrandPartInfo(AcBrand.SHARP, "CAP-SH-25UF 450V", "Sharp Sayonara Panas", "0.5–1 PK umum memakai 20–25 µF + 1.5 µF kotak"),
            BrandPartInfo(AcBrand.SAMSUNG, "CAP-SM-25UF / 30UF", "Samsung AR-Standar", "Dual/Single capacitor 450VAC tahan suhu 85°C"),
            BrandPartInfo(AcBrand.GREE, "CAP-GR-25UF / 35UF", "Gree MOO/C3E Standar", "25 µF (1 PK) atau 35 µF (1.5 PK) 450VAC"),
            BrandPartInfo(AcBrand.POLYTRON, "CAP-PL-20UF / 25UF", "Polytron PAC Neuva", "0.5 PK: 15–20 µF | 1 PK: 25 µF 450VAC"),
          ),
        recommendedSparepartBrands = listOf("Shizuki (Jepang)", "Nichicon", "Unicon", "Ducati Energia", "CBB65 Original OEM"),
        manualBookId = "mb_capacitor",
      ),
      AcComponent(
        id = "comp_evaporator",
        name = "Evaporator Coil & Filter Udara",
        unitLocation = "Unit Indoor",
        actionType = RepairActionType.REPAIR_CLEAN,
        visualType = ComponentVisualType.PHOTO_EVAPORATOR,
        summary =
          "Sirip aluminium dan pipa tembaga penyerap panas ruangan. Penumpukan debu dan lendir jamur menghambat pertukaran dingin.",
        repairVsReplaceGuide =
          "CUKUP DIPERBAIKI / DICUCI STEAM. Hanya perlu diganti atau dilas jika pipa U-bend tembaga korosi berlubang dan bocor halus.",
        difficulty = "Pemula (Filter) / Teknisi (Cuci Steam)",
        estimatedTime = "30–60 menit",
        toolsNeeded = listOf("Mesin steam jet cleaner", "Plastik terpal cuci AC", "Sikat lembut", "Cairan pembersih evaporator"),
        safetyWarning =
          "Tutup modul PCB indoor di sebelah kanan dengan plastik kedap air sebelum menyemprotkan air ke kisi evaporator.",
        symptomWeights =
          mapOf(
            "sym_weak_airflow" to 45,
            "sym_not_cold" to 25,
            "sym_frost_ice" to 35,
            "sym_bad_odor" to 40,
            "sym_water_drip" to 25,
          ),
        brandParts =
          listOf(
            BrandPartInfo(AcBrand.DAIKIN, "EVAP-FTKQ / FTC Series", "Daikin Blue Fin / Titanium Apatite", "Gunakan semprotan air bertekanan sedang agar sirip tidak penyok"),
            BrandPartInfo(AcBrand.PANASONIC, "EVAP-CS-PU / YN", "Panasonic Blue Fin Condenser", "Perhatikan sensor ion Nanoe-G saat menutup bagian modul"),
            BrandPartInfo(AcBrand.LG, "EVAP-LG-GOLD", "LG Gold Fin Anti Karat", "Lapisan emas tahan korosi udara pantai"),
            BrandPartInfo(AcBrand.SHARP, "EVAP-SH-AH", "Sharp Ion Plasmacluster", "Lepas unit modul ionizer sebelum pencucian basah"),
            BrandPartInfo(AcBrand.GREE, "EVAP-GR-GOLDEN", "Gree Golden Fin", "Bongkar talang air lepas-pasang untuk pembersihan menyeluruh"),
          ),
        recommendedSparepartBrands = listOf("Suku Cadang OEM Merek Asli", "Coil Cleaner Non-Acid (Nu-Calgon / ProClean)"),
        manualBookId = "mb_evaporator_drain",
      ),
      AcComponent(
        id = "comp_drain_pipe",
        name = "Talang Air & Selang Pembuangan (Drain)",
        unitLocation = "Unit Indoor",
        actionType = RepairActionType.REPAIR_CLEAN,
        visualType = ComponentVisualType.DIAGRAM_DRAIN_PIPE,
        summary =
          "Saluran penampung kondensasi air dingin dari evaporator menuju keluar ruangan. Sering tersumbat lendir/lumut (jelly).",
        repairVsReplaceGuide =
          "PERBAIKI & KURAS dengan tembakan air/vakum drain. Ganti selang fleksibel hanya jika selang getas, pecah, atau terlipat.",
        difficulty = "Pemula (DIY)",
        estimatedTime = "20–40 menit",
        toolsNeeded = listOf("Pompa vakum / blower", "Kawat fleksibel pembersih", "Waterpass kecil", "Selang drain 5/8 inci"),
        safetyWarning =
          "Pastikan posisi selang pembuangan memiliki kemiringan turun minimal 2° dan tidak melengkung naik (jebakan air).",
        symptomWeights =
          mapOf(
            "sym_water_drip" to 60,
            "sym_bad_odor" to 25,
          ),
        brandParts =
          listOf(
            BrandPartInfo(AcBrand.DAIKIN, "DRN-DK-5/8", "Daikin Tray + Selang Isolasi", "Selang wajib dibungkus armaflex agar tidak berembun di plafon"),
            BrandPartInfo(AcBrand.PANASONIC, "DRN-PN-16MM", "Panasonic Talang Lepas", "Pastikan klik pengunci talang bawah rapat kembali"),
            BrandPartInfo(AcBrand.LG, "DRN-LG-DUAL", "LG Dual Tray", "Bersihkan lubang pembuangan sisi kiri dan kanan talang"),
            BrandPartInfo(AcBrand.POLYTRON, "DRN-PL-16MM", "Polytron Drain", "Cek sambungan karet konektor belakang indoor"),
          ),
        recommendedSparepartBrands = listOf("Pipa PVC Rucika 5/8\"", "Selang Spiral Toyox", "Armaflex Insulation"),
        manualBookId = "mb_evaporator_drain",
      ),
      AcComponent(
        id = "comp_thermistor",
        name = "Sensor Thermistor Suhu (NTC Ruang & Pipa)",
        unitLocation = "Unit Indoor / Outdoor",
        actionType = RepairActionType.REPLACE,
        visualType = ComponentVisualType.PHOTO_PCB_THERMISTOR,
        summary =
          "Sensor pengukur suhu udara ruangan (ujung plastik hitam) dan suhu pipa tembaga evaporator (ujung tabung tembaga).",
        repairVsReplaceGuide =
          "WAJIB DIGANTI BARU bila nilai resistansi (kΩ) menyimpang jauh saat diukur multimeter atau kabel putus digigit tikus.",
        difficulty = "Menengah",
        estimatedTime = "25–45 menit",
        toolsNeeded = listOf("Multimeter digital (Skala Ω / kΩ)", "Obeng (+)", "Thermal paste", "Kabel ties"),
        safetyWarning =
          "Jangan mengganti thermistor dengan nilai hambatan (kΩ) yang berbeda dari spesifikasi merek karena kompresor bisa gagal cut-off.",
        symptomWeights =
          mapOf(
            "sym_blink_timer" to 40,
            "sym_auto_off" to 40,
            "sym_frost_ice" to 30,
            "sym_not_cold" to 20,
          ),
        brandParts =
          listOf(
            BrandPartInfo(AcBrand.DAIKIN, "3P369738-1 (20 kΩ)", "Daikin R32 / FTKQ", "NTC Ruang 20 kΩ, NTC Pipa 20 kΩ @ 25°C"),
            BrandPartInfo(AcBrand.PANASONIC, "A744350 (15 kΩ / 20 kΩ)", "Panasonic Si-Biru", "NTC Pipa 20 kΩ & NTC Ruang 15 kΩ @ 25°C"),
            BrandPartInfo(AcBrand.LG, "EBG611068 (10 kΩ / 5 kΩ)", "LG Dual Inverter", "NTC Ruang 10 kΩ, NTC Pipa 5 kΩ @ 25°C"),
            BrandPartInfo(AcBrand.SHARP, "NTC-SH-10K", "Sharp J-Tech / Sayonara", "Umumnya memakai dual sensor 10 kΩ @ 25°C"),
            BrandPartInfo(AcBrand.SAMSUNG, "DB32-00181A (10 kΩ)", "Samsung Digital Inverter", "Sensor 10 kΩ soket putih 2/4 pin"),
            BrandPartInfo(AcBrand.GREE, "39000059 (15 kΩ / 20 kΩ)", "Gree Inverter & Standar", "Sensor udara 15 kΩ & sensor pipa tembaga 20 kΩ"),
            BrandPartInfo(AcBrand.MITSUBISHI, "E22 729 308 (10 kΩ)", "Mitsubishi Mr. Slim", "Sensor NTC presisi 10 kΩ @ 25°C"),
          ),
        recommendedSparepartBrands = listOf("Original OEM Sesuai Merek", "Thermistor Universal 5k/10k/15k/20k"),
        manualBookId = "mb_thermistor_pcb",
      ),
      AcComponent(
        id = "comp_pcb_module",
        name = "Modul PCB Kontrol & IPM Inverter",
        unitLocation = "Unit Indoor / Outdoor",
        actionType = RepairActionType.REPLACE,
        visualType = ComponentVisualType.PHOTO_PCB_THERMISTOR,
        summary =
          "Otak elektronik pengatur kecepatan kipas, katup ekspansi, komunikasi sinyal indoor-outdoor, serta daya kompresor Inverter.",
        repairVsReplaceGuide =
          "BISA DIPERBAIKI jika hanya sekring (fuse) putus, relai 12V gosong, atau elko kembung. WAJIB GANTI MODUL jika IC mikrokontroler / IPM Inverter short.",
        difficulty = "Teknisi Ahli",
        estimatedTime = "45–90 menit",
        toolsNeeded = listOf("Multimeter digital", "Solder & timah", "Obeng isolasi", "Pembersih PCB Contact Cleaner"),
        safetyWarning =
          "Bahaya tegangan tinggi DC 310V pada kapasitor besar PCB Outdoor Inverter! Tunggu 10 menit setelah MCB dimatikan.",
        symptomWeights =
          mapOf(
            "sym_blink_timer" to 45,
            "sym_mcb_trip" to 40,
            "sym_outdoor_off" to 30,
            "sym_remote_dead" to 35,
            "sym_bad_odor" to 15,
          ),
        brandParts =
          listOf(
            BrandPartInfo(AcBrand.DAIKIN, "PCB-2P482725 / IPM", "Daikin Flash Inverter", "Cek dulu error U4 (komunikasi kabel indoor-outdoor)"),
            BrandPartInfo(AcBrand.PANASONIC, "A746936 Main PCB", "Panasonic Inverter Eolia", "Periksa fuse 3.15A dan varistor pelindung lonjakan tegangan"),
            BrandPartInfo(AcBrand.LG, "EBR837490 Inverter", "LG Dual Inverter PCB", "Dilengkapi proteksi PFC & modul IPM terintegrasi"),
            BrandPartInfo(AcBrand.SAMSUNG, "DB92-04832A Mainboard", "Samsung Digital Inverter", "Sering muncul kode E1 01 jika komunikasi terputus"),
            BrandPartInfo(AcBrand.GREE, "300002060198 PCB", "Gree G-Tech / MOO5", "Tersedia modul indoor & outdoor terpisah"),
            BrandPartInfo(AcBrand.POLYTRON, "PCB-PL-NEUVA", "Polytron Neuva Ice", "Cocokkan kode soket motor PG & swing 5 pin"),
          ),
        recommendedSparepartBrands = listOf("PCB Original Pabrikan", "Modul Universal QD-U03A+ (khusus Non-Inverter darurat)"),
        manualBookId = "mb_thermistor_pcb",
      ),
      AcComponent(
        id = "comp_refrigerant_valve",
        name = "Jalur Pipa Refrigerant (Freon) & Neple Flare",
        unitLocation = "Jalur Pipa & Valve Outdoor",
        actionType = RepairActionType.INSPECT_REFILL,
        visualType = ComponentVisualType.DIAGRAM_FREON_VALVE,
        summary =
          "Sirkulasi gas pendingin (R32 / R410A / R22) beserta sambungan kuningan (flare nut) antara unit indoor dan outdoor.",
        repairVsReplaceGuide =
          "PERBAIKI SAMBUNGAN FLARE / LAS KEBOCORAN dahulu sebelum mengisi freon ulang. Jangan sekadar tambah freon tanpa mencari titik bocor!",
        difficulty = "Teknisi Ahli (Alat Manifold & Vakum)",
        estimatedTime = "60–90 menit",
        toolsNeeded = listOf("Manifold Gauge R32/R410A", "Pompa Vakum AC", "Kunci Inggris & Kunci L", "Air sabun / Leak detector", "Timbangan Freon"),
        safetyWarning =
          "Gas R32 bersifat sedikit mudah terbakar (A2L). Dilarang mengelas pipa yang masih berisi sisa gas bertekanan!",
        symptomWeights =
          mapOf(
            "sym_not_cold" to 40,
            "sym_frost_ice" to 45,
            "sym_hot_pipe" to 45,
            "sym_auto_off" to 20,
          ),
        brandParts =
          listOf(
            BrandPartInfo(AcBrand.DAIKIN, "R32 (140–160 PSI)", "Daikin Inverter & Standar", "Gunakan pipa tembaga ketebalan min. 0.6 mm (Hoda/Tateyama)"),
            BrandPartInfo(AcBrand.PANASONIC, "R32 (140–160 PSI)", "Panasonic Si-Biru", "Wajib vakum 15–20 menit hingga -30 inHg sebelum buka kran"),
            BrandPartInfo(AcBrand.LG, "R32 / R410A (130–160 PSI)", "LG DualCool", "Inverter wajib isi berdasarkan berat gram (timbangan), bukan hanya PSI"),
            BrandPartInfo(AcBrand.SHARP, "R32 (140–160 PSI)", "Sharp J-Tech", "Cek neple 1/4\" dan 3/8\" di kran 2-way/3-way outdoor"),
            BrandPartInfo(AcBrand.GREE, "R32 (140–160 PSI)", "Gree F1/MOO5", "Tekanan pipa hisap normal saat dingin stabil 140–155 PSI"),
          ),
        recommendedSparepartBrands = listOf("Freon Chemours / Dupont", "Klea R32/R410A", "Bailian R32", "Pipa Tembaga Hoda / Kembla"),
        manualBookId = "mb_freon_leak",
      ),
      AcComponent(
        id = "comp_compressor",
        name = "Kompresor Unit Outdoor (Rotary / Twin Rotary)",
        unitLocation = "Unit Outdoor",
        actionType = RepairActionType.REPLACE,
        visualType = ComponentVisualType.PHOTO_COMPRESSOR_FAN,
        summary =
          "Pompa jantung sistem AC yang memampatkan gas freon bertekanan tinggi. Kerusakan gulungan atau macet menyebabkan MCB turun.",
        repairVsReplaceGuide =
          "PERIKSA OVERLOAD & KAPASITOR DULU. Jika lilitan spul terukur short ke bodi (grounding) atau kompresi hilang, kompresor wajib DIGANTI.",
        difficulty = "Teknisi Ahli (Las & Vakum)",
        estimatedTime = "120–180 menit",
        toolsNeeded = listOf("Las Oksigen-LPG / Brazing", "Tang Ampere & Megger/Multimeter", "Pompa Vakum", "Manifold Gauge"),
        safetyWarning =
          "Pastikan sistem dibilas (flushing R11) dan divakum sempurna saat mengganti kompresor agar oli baru tidak terkontaminasi asam.",
        symptomWeights =
          mapOf(
            "sym_mcb_trip" to 50,
            "sym_outdoor_off" to 35,
            "sym_noisy_outdoor" to 35,
            "sym_hot_pipe" to 30,
            "sym_not_cold" to 25,
          ),
        brandParts =
          listOf(
            BrandPartInfo(AcBrand.DAIKIN, "Swing Compressor 1YC / 2YC", "Daikin Original Swing", "Minim gesekan internal, cek tahanan C-S-R seimbang pada tipe Inverter"),
            BrandPartInfo(AcBrand.PANASONIC, "5RS102 / 9RS Series", "Panasonic Rotary R32", "Periksa overload klixon di atas kepala kompresor terlebih dahulu"),
            BrandPartInfo(AcBrand.LG, "Twin Rotary BLDC", "LG Dual Inverter", "Tahanan U-V-W harus identik (±1–3 Ω) dan tidak nyambung ke bodi"),
            BrandPartInfo(AcBrand.GREE, "Landa / GMCC Rotary", "Gree Heavy Duty", "Kompatibel dengan tipe R32 sesuai kapasitas BTU (5000–18000 BTU)"),
          ),
        recommendedSparepartBrands = listOf("Daikin Swing OEM", "GMCC (Toshiba-Midea)", "Panasonic Rotary", "Landa (Gree)", "LG Twin Rotary"),
        manualBookId = "mb_compressor_fan",
      ),
      AcComponent(
        id = "comp_fan_outdoor",
        name = "Motor Fan & Baling-Baling Condenser Outdoor",
        unitLocation = "Unit Outdoor",
        actionType = RepairActionType.REPLACE,
        visualType = ComponentVisualType.PHOTO_COMPRESSOR_FAN,
        summary =
          "Kipas pembuang panas kondensor outdoor. Jika macet atau lambat, kompresor kepanasan dan otomatis mati (overload cut-off).",
        repairVsReplaceGuide =
          "BISA DIPERBAIKI jika hanya daun kipas kotor/retak atau kapasitor fan (1.5–2 µF) lemah. GANTI MOTOR jika as macet atau lilitan putus.",
        difficulty = "Menengah",
        estimatedTime = "30–50 menit",
        toolsNeeded = listOf("Obeng (+)", "Kunci pas 10/12", "Multimeter", "Kapasitor fan baru (non-inverter)"),
        safetyWarning =
          "Perhatikan arah ulir mur baling-baling (banyak merek memakai ulir terbalik/kiri) agar as motor tidak patah saat dibuka.",
        symptomWeights =
          mapOf(
            "sym_auto_off" to 45,
            "sym_noisy_outdoor" to 40,
            "sym_hot_pipe" to 30,
            "sym_outdoor_off" to 20,
          ),
        brandParts =
          listOf(
            BrandPartInfo(AcBrand.DAIKIN, "3P331466 / DC Fan Motor", "Daikin Inverter / Standar", "Tipe Inverter memakai motor DC 5 kabel (sering kode error H6/E7)"),
            BrandPartInfo(AcBrand.PANASONIC, "ARW61 / L6CBYYYL", "Panasonic Outdoor Motor", "Cek panjang as & arah putaran CW/CCW sebelum membeli"),
            BrandPartInfo(AcBrand.LG, "EAU620040 DC Motor", "LG Dual Inverter", "Motor BLDC 310VDC 5 pin, sangat sensitif terhadap kelembaban soket"),
            BrandPartInfo(AcBrand.SHARP, "FMOT-SH-25W", "Sharp Standar & Inverter", "20–30 Watt 220V atau DC 310V sesuai seri"),
          ),
        recommendedSparepartBrands = listOf("Nidec / Shibaura OEM", "YDK Motor", "Original Merek AC"),
        manualBookId = "mb_compressor_fan",
      ),
      AcComponent(
        id = "comp_blower_indoor",
        name = "Blower Silinder & Bearing Motor Fan Indoor",
        unitLocation = "Unit Indoor",
        actionType = RepairActionType.REPAIR_CLEAN,
        visualType = ComponentVisualType.DIAGRAM_BLOWER_WHEEL,
        summary =
          "Roda kipas panjang (cross-flow fan) di dalam indoor dan bantalan karet bearing di ujung kirinya.",
        repairVsReplaceGuide =
          "UMUMNYA DIPERBAIKI dengan mencuci kerak debu di sirip blower dan melumasi/mengganti karet bearing kiri seharga murah. Ganti blower jika sirip patah.",
        difficulty = "Menengah",
        estimatedTime = "40–60 menit",
        toolsNeeded = listOf("Obeng (+)", "Kunci L 2.5/3mm (baut set blower)", "Gemuk/grease tahan panas", "Steam cleaner"),
        safetyWarning =
          "Jangan memaksa mencungkil blower plastik sebelum baut pengunci L di sisi kanan as motor dikendurkan.",
        symptomWeights =
          mapOf(
            "sym_noisy_indoor" to 60,
            "sym_weak_airflow" to 35,
            "sym_bad_odor" to 30,
          ),
        brandParts =
          listOf(
            BrandPartInfo(AcBrand.DAIKIN, "BLW-DK-620MM + Bearing", "Daikin FTC / FTKQ", "Karet bearing kiri sering aus menyebabkan bunyi 'krek-krek'"),
            BrandPartInfo(AcBrand.PANASONIC, "CWH02C / Bearing Bush", "Panasonic Si-Biru", "Gunakan kunci L untuk membuka kunci as motor di kanan blower"),
            BrandPartInfo(AcBrand.LG, "5901A / Cross Flow", "LG DualCool", "Seimbangkan klip pemberat (balancing clip) jangan sampai lepas"),
            BrandPartInfo(AcBrand.POLYTRON, "BLW-PL-580MM", "Polytron Neuva", "Cek keretakan rumah bearing plastik kiri"),
          ),
        recommendedSparepartBrands = listOf("Bearing NSK / Koyo 608ZZ", "Karet Bearing OEM", "Original Cross-Flow Fan"),
        manualBookId = "mb_indoor_blower",
      ),
      AcComponent(
        id = "comp_swing_receiver",
        name = "Motor Swing Louver & Sensor Receiver IR",
        unitLocation = "Unit Indoor",
        actionType = RepairActionType.REPLACE,
        visualType = ComponentVisualType.DIAGRAM_FILTER_SWING,
        summary =
          "Motor stepper 5-pin penggerak sirip pengarah angin dan papan kecil penerima sinyal infra merah dari remote AC.",
        repairVsReplaceGuide =
          "CEK SOKET & BATERAI REMOTE DULU. Jika gigi gir dalam motor swing rontok atau receiver korosi terkena embun, GANTI BARU.",
        difficulty = "Pemula – Menengah",
        estimatedTime = "20–35 menit",
        toolsNeeded = listOf("Obeng (+)", "Multimeter", "Contact cleaner", "Kamera HP (untuk cek sinar IR remote)"),
        safetyWarning =
          "Pastikan jumlah pin soket (5 pin / 4 pin) dan tegangan (5V atau 12V DC) motor swing sama persis dengan bawaan.",
        symptomWeights =
          mapOf(
            "sym_swing_stuck" to 70,
            "sym_remote_dead" to 65,
          ),
        brandParts =
          listOf(
            BrandPartInfo(AcBrand.DAIKIN, "MP24Z / 12VDC 5-Pin", "Daikin Louver Motor", "Stepper motor 12VDC 5 kabel + modul receiver LED display"),
            BrandPartInfo(AcBrand.PANASONIC, "24BYJ48 / 12VDC", "Panasonic Swing & Display", "Perhatikan jalur kabel soket putih di bawah tutup evaporator"),
            BrandPartInfo(AcBrand.LG, "EAU6286 / 12VDC", "LG Louver Stepper", "Cek juga kait plastik pengunci daun swing jangan sampai patah"),
            BrandPartInfo(AcBrand.SHARP, "SMOT-SH-12V", "Sharp Stepper & Receiver", "Receiver sering berembun jika isolasi busa belakang tipis"),
          ),
        recommendedSparepartBrands = listOf("Stepper 24BYJ48 / MP24GA", "Original Receiver Module"),
        manualBookId = "mb_indoor_blower",
      ),
    )

  val brandErrorCodes: List<BrandErrorCode> =
    listOf(
      BrandErrorCode("ec_dk_u4", AcBrand.DAIKIN, "U4", "Gangguan komunikasi kabel antara unit Indoor & Outdoor", "Cek kabel penghubung 1-2-3 atau modul PCB", "comp_pcb_module", "mb_thermistor_pcb"),
      BrandErrorCode("ec_dk_a5", AcBrand.DAIKIN, "A5", "Pembekuan evaporator (Anti-Freeze) / tekanan tinggi", "Cuci evaporator kotor atau cek thermistor pipa", "comp_evaporator", "mb_evaporator_drain"),
      BrandErrorCode("ec_dk_f3", AcBrand.DAIKIN, "F3 / U0", "Suhu pipa discharge tinggi / Freon berkurang", "Cek kebocoran flare nut & isi ulang freon R32", "comp_refrigerant_valve", "mb_freon_leak"),
      BrandErrorCode("ec_dk_h6", AcBrand.DAIKIN, "H6 / E7", "Motor fan outdoor macet atau sensor posisi kompresor error", "Periksa motor fan DC outdoor & kabel soket", "comp_fan_outdoor", "mb_compressor_fan"),

      BrandErrorCode("ec_pn_h11", AcBrand.PANASONIC, "H11", "Kesalahan komunikasi antara Indoor dan Outdoor", "Periksa sambungan kabel sinyal & sekring PCB outdoor", "comp_pcb_module", "mb_thermistor_pcb"),
      BrandErrorCode("ec_pn_f91", AcBrand.PANASONIC, "F91", "Sirkulasi pendingin abnormal / freon habis", "Cek kebocoran pipa tembaga & tekanan manifold", "comp_refrigerant_valve", "mb_freon_leak"),
      BrandErrorCode("ec_pn_h23", AcBrand.PANASONIC, "H23 / H14", "Sensor thermistor pipa / udara indoor rusak", "Ukur resistansi thermistor (15-20 kΩ) & ganti jika putus", "comp_thermistor", "mb_thermistor_pcb"),
      BrandErrorCode("ec_pn_h97", AcBrand.PANASONIC, "H97", "Motor fan outdoor terkunci / tidak berputar", "Cek baling-baling terganjal atau motor fan rusak", "comp_fan_outdoor", "mb_compressor_fan"),

      BrandErrorCode("ec_lg_ch05", AcBrand.LG, "CH05", "Komunikasi kabel sinyal indoor-outdoor terputus", "Cek kabel L-N-C & papan PCB outdoor", "comp_pcb_module", "mb_thermistor_pcb"),
      BrandErrorCode("ec_lg_ch38", AcBrand.LG, "CH38", "Kekurangan gas refrigerant (Freon bocor)", "Cek flare nut, vakum ulang, dan isi R32 sesuai gram", "comp_refrigerant_valve", "mb_freon_leak"),
      BrandErrorCode("ec_lg_ch01", AcBrand.LG, "CH01 / CH02", "Sensor suhu ruangan atau pipa evaporator error", "Ganti sensor thermistor 10 kΩ / 5 kΩ", "comp_thermistor", "mb_thermistor_pcb"),
      BrandErrorCode("ec_lg_ch21", AcBrand.LG, "CH21", "Tegangan/arus IPM Kompresor berlebih", "Cek kompresor & modul IPM PCB outdoor", "comp_compressor", "mb_compressor_fan"),

      BrandErrorCode("ec_sh_c1", AcBrand.SHARP, "C1 / Timer Kedip 1x", "Sensor thermistor evaporator atau udara bermasalah", "Cek soket sensor 10 kΩ dan bersihkan korosi", "comp_thermistor", "mb_thermistor_pcb"),
      BrandErrorCode("ec_sh_e7", AcBrand.SHARP, "E7 / U4", "Error komunikasi atau fan motor outdoor terhambat", "Periksa kabel komunikasi & putaran fan outdoor", "comp_fan_outdoor", "mb_compressor_fan"),
      BrandErrorCode("ec_sh_f1", AcBrand.SHARP, "F1 / H1", "Proteksi modul / arus lebih kompresor", "Periksa kapasitor (non-inverter) atau modul IPM", "comp_capacitor", "mb_capacitor"),

      BrandErrorCode("ec_sm_e101", AcBrand.SAMSUNG, "E1 01", "Kegagalan komunikasi indoor ke outdoor selama >1 menit", "Cek kabel koneksi F1-F2 & sekring PCB outdoor", "comp_pcb_module", "mb_thermistor_pcb"),
      BrandErrorCode("ec_sm_e121", AcBrand.SAMSUNG, "E1 21 / E1 22", "Thermistor suhu ruangan atau koil indoor putus/short", "Ukur dengan multimeter (10 kΩ @ 25°C) lalu ganti", "comp_thermistor", "mb_thermistor_pcb"),
      BrandErrorCode("ec_sm_e422", AcBrand.SAMSUNG, "E4 22", "Sumbatan aliran refrigerant (katup EEV / freon kurang)", "Cek kran outdoor terbuka penuh & cek kebocoran", "comp_refrigerant_valve", "mb_freon_leak"),

      BrandErrorCode("ec_gr_f0", AcBrand.GREE, "F0", "Kekurangan freon atau sistem tersumbat", "Uji kebocoran pipa & isi freon R32 sesuai spesifikasi", "comp_refrigerant_valve", "mb_freon_leak"),
      BrandErrorCode("ec_gr_e1", AcBrand.GREE, "E1", "Proteksi tekanan tinggi sistem / kondensor kotor", "Cuci kondensor outdoor & cek fan outdoor", "comp_fan_outdoor", "mb_compressor_fan"),
      BrandErrorCode("ec_gr_h6", AcBrand.GREE, "H6", "Motor fan indoor tidak memberi sinyal feedback", "Cek motor blower indoor & soket 3-pin PG feedback", "comp_blower_indoor", "mb_indoor_blower"),

      BrandErrorCode("ec_mt_blink2", AcBrand.MITSUBISHI, "Kedip 2x / E6", "Komunikasi indoor-outdoor terganggu", "Periksa terminal S1-S2-S3 dan PCB outdoor", "comp_pcb_module", "mb_thermistor_pcb"),
      BrandErrorCode("ec_mt_blink4", AcBrand.MITSUBISHI, "Kedip 4x / P1", "Sensor thermistor ruangan/pipa abnormal", "Ganti thermistor 10 kΩ asli Mitsubishi", "comp_thermistor", "mb_thermistor_pcb"),

      BrandErrorCode("ec_pl_e1", AcBrand.POLYTRON, "E1 / E2", "Sensor suhu ruangan (E1) atau sensor pipa (E2) error", "Cek soket sensor pada box PCB sebelah kanan indoor", "comp_thermistor", "mb_thermistor_pcb"),
      BrandErrorCode("ec_pl_e4", AcBrand.POLYTRON, "E4 / F4", "Motor fan indoor tidak berputar atau feedback hilang", "Cek kapasitor fan indoor 1.5 µF & bearing blower", "comp_blower_indoor", "mb_indoor_blower"),
    )

  val manualBooks: List<ManualBook> =
    listOf(
      ManualBook(
        id = "mb_capacitor",
        title = "Manual Book: Cek & Ganti Kapasitor Outdoor",
        subtitle = "Panduan teknis pengukuran mikrofarad (µF) dan penggantian kapasitor AC Non-Inverter.",
        unitLocation = "Unit Outdoor",
        estimatedMinutes = 25,
        applicableBrands = listOf(AcBrand.DAIKIN, AcBrand.PANASONIC, AcBrand.LG, AcBrand.SHARP, AcBrand.SAMSUNG, AcBrand.GREE, AcBrand.POLYTRON),
        tools = listOf("Obeng (+) isolasi", "Multimeter mode Capacitance (µF)", "Tang lancip", "Kapasitor baru 450VAC sesuai ukuran"),
        safetyNotes =
          listOf(
            "Matikan MCB listrik AC sebelum membuka tutup atas unit outdoor.",
            "Kapasitor menyimpan tegangan kejut tinggi meski listrik mati. Hubung singkat kedua kakinya memakai obeng berpegangan karet sebelum menyentuh.",
            "Catatan: AC tipe Full Inverter tidak memiliki kapasitor tabung ini — gunakan Manual Book PCB & Inverter.",
          ),
        specs =
          listOf(
            "Kapasitas 0.5 – 0.75 PK" to "15 – 20 µF / 450 VAC",
            "Kapasitas 1 PK" to "25 – 30 µF / 450 VAC",
            "Kapasitas 1.5 – 2 PK" to "35 – 50 µF / 450 VAC",
            "Kapasitor Fan Outdoor" to "1.5 – 2.5 µF / 450 VAC",
            "Toleransi Kerusakan" to "Turun >15% atau fisik kembung = Ganti",
          ),
        steps =
          listOf(
            ManualStep(
              1,
              "Putuskan Daya & Buka Tutup Atas Outdoor",
              "Turunkan saklar MCB khusus AC, tunggu 2 menit, lalu buka sekrup penutup atas atau panel servis samping pada unit outdoor.",
              caution = "Pastikan tidak ada tegangan menggunakan tespen sebelum menyentuh kabel.",
            ),
            ManualStep(
              2,
              "Kosongkan Muatan Listrik (Discharge)",
              "Tempelkan batang logam obeng berpegangan karet menyilang pada pin C, HERM, dan FAN kapasitor selama 2 detik untuk membuang sisa listrik.",
            ),
            ManualStep(
              3,
              "Foto Susunan Kabel Terminal (C - HERM - FAN)",
              "Ambil foto posisi warna kabel sebelum mencabut! Pada Dual Capacitor: C = Common (Listrik/Overload), HERM = Kompresor, FAN = Motor Kipas.",
              specHighlight = "C = Common | HERM = Kompresor | FAN = Kipas",
            ),
            ManualStep(
              4,
              "Ukur Nilai Kapasitor dengan Multimeter",
              "Cabut semua skun kabel, atur multimeter ke mode kapasitansi (µF / nF). Tempelkan probe ke C dan HERM, lalu bandingkan dengan angka yang tercetak di bodi kapasitor.",
              specHighlight = "Contoh label 25 µF: Layak jika terbaca 23.5 – 26.5 µF.",
            ),
            ManualStep(
              5,
              "Pasang Kapasitor Baru & Uji Coba",
              "Pasang kapasitor pengganti dengan nilai µF dan tegangan (min. 450VAC) yang sama persis. Kencangkan skun kabel agar tidak longgar (mencegah percikan api), tutup casing, lalu nyalakan MCB.",
            ),
          ),
        relatedComponentIds = listOf("comp_capacitor"),
      ),
      ManualBook(
        id = "mb_evaporator_drain",
        title = "Manual Book: Cuci Evaporator & Atasi Bocor Air",
        subtitle = "SOP pembersihan kisi evaporator, pembersihan talang kondensat, dan pengurasan selang drain.",
        unitLocation = "Unit Indoor",
        estimatedMinutes = 45,
        applicableBrands = AcBrand.entries,
        tools = listOf("Plastik terpal cuci AC", "Steam Jet Cleaner (tekanan sedang)", "Obeng (+)", "Sikat halus / kuas", "Vakum / pompa drain"),
        safetyNotes =
          listOf(
            "Cabut steker listrik atau matikan MCB sebelum menyemprotkan air ke unit indoor.",
            "Bungkus rapi kotak PCB kanan dan sensor receiver dengan plastik & lakban agar tidak korslet.",
            "Jangan arahkan semprotan air bertekanan tinggi menyamping karena akan membengkokkan sirip aluminium evaporator.",
          ),
        specs =
          listOf(
            "Tekanan Air Steam Aman" to "40 – 70 Bar (arah tegak lurus kisi)",
            "Kemiringan Selang Drain" to "Minimal turun 2° – 5° menuju luar",
            "Interval Cuci Rutin" to "Setiap 3 – 4 bulan sekali",
          ),
        steps =
          listOf(
            ManualStep(
              1,
              "Buka Cover Depan & Lepas Filter Udara",
              "Angkat kap depan indoor, tarik kedua saringan filter debu, lalu buka sekrup tersembunyi di balik penutup kecil untuk melepas casing bodi indoor.",
            ),
            ManualStep(
              2,
              "Pasang Plastik Pelindung PCB & Talang Terpal",
              "Tutup seluruh area kotak modul listrik di sisi kanan memakai plastik kecil. Pasang plastik terpal cuci AC melingkari bagian belakang dan bawah unit indoor.",
              caution = "Air yang masuk ke modul PCB dapat menyebabkan error atau konsleting saat dinyalakan.",
            ),
            ManualStep(
              3,
              "Lepas & Cuci Talang Air Depan (Drain Tray)",
              "Pada tipe tertentu (Gree, Panasonic, Daikin baru), lepas pengunci talang air agar lendir jamur (jelly) yang menyumbat lubang pembuangan bisa disikat bersih.",
            ),
            ManualStep(
              4,
              "Semprot Evaporator & Blower Silinder",
              "Semprotkan air bertekanan sedang searah alur kisi dari atas ke bawah. Tahan sirip blower dengan tangan agar tidak berputar kencang saat disemprot (mencegah kerusakan dinamo PCB).",
              specHighlight = "Tahan daun blower saat disemprot air!",
            ),
            ManualStep(
              5,
              "Tembak / Vakum Selang Pembuangan",
              "Semprot atau hisap ujung selang pembuangan dari luar maupun dari lubang talang indoor sampai kotoran lendir keluar tuntas dan air mengalir lancar.",
            ),
          ),
        relatedComponentIds = listOf("comp_evaporator", "comp_drain_pipe"),
      ),
      ManualBook(
        id = "mb_thermistor_pcb",
        title = "Manual Book: Cek Thermistor, PCB & Kode Error",
        subtitle = "Cara membaca kedipan error semua merek, mengukur sensor NTC, dan memeriksa fuse/relai PCB.",
        unitLocation = "Unit Indoor & Outdoor",
        estimatedMinutes = 35,
        applicableBrands = AcBrand.entries,
        tools = listOf("Multimeter Digital (Ω & VAC/VDC)", "Obeng (+)", "Remote AC Asli", "Contact Cleaner"),
        safetyNotes =
          listOf(
            "Pada PCB Inverter Outdoor, kapasitor DC besar tetap menyimpan 310V DC beberapa menit setelah listrik dimatikan.",
            "Gunakan gelang/alas anti-statis atau hindari menyentuh kaki IC mikrokontroler secara langsung.",
          ),
        specs =
          listOf(
            "NTC LG / Sharp / Samsung / Mitsu" to "10 kΩ (Ruang) / 5–10 kΩ (Pipa) @ 25°C",
            "NTC Daikin / Panasonic / Gree" to "15 kΩ – 20 kΩ @ 25°C",
            "Tegangan Komunikasi Sinyal" to "Berdenyut 15V – 55V DC (Inverter)",
            "Tegangan Fuse PCB Utama" to "3.15A / 250V (Indoor) | 20–25A (Outdoor)",
          ),
        steps =
          listOf(
            ManualStep(
              1,
              "Ambil Kode Error via Remote / Hitung Kedipan LED",
              "Lihat layar LED atau masuk mode diagnosa remote (Daikin: tahan CANCEL 5 dtk; Panasonic: tekan CHECK 5 dtk; LG/Gree/Polytron: langsung tampil kode di layar).",
              specHighlight = "Cocokkan kode dengan tab Kode Error Merek di aplikasi.",
            ),
            ManualStep(
              2,
              "Ukur Sensor Thermistor (NTC) pada Suhu 25°C",
              "Cabut soket thermistor dari PCB. Atur multimeter ke skala 20k Ω. Saat sensor dipegang tangan (hangat), nilai resistansi harus turun perlahan. Jika terbaca 'OL' (putus) atau '0 Ω' (short), ganti thermistor.",
              specHighlight = "Suhu naik -> Hambatan (kΩ) harus turun.",
            ),
            ManualStep(
              3,
              "Periksa Kabel Komunikasi Indoor–Outdoor",
              "Banyak error komunikasi (Daikin U4, Panasonic H11, LG CH05, Samsung E1 01) disebabkan sambungan kabel sinyal putus, berkarat di terminal, atau digigit tikus.",
            ),
            ManualStep(
              4,
              "Cek Sekring (Fuse) & Tegangan Relai PCB",
              "Ukur kontinuitas fuse kaca/keramik pada PCB indoor maupun outdoor. Periksa secara visual apakah ada elko mengembung atau jalur tembaga gosong di balik papan PCB.",
            ),
          ),
        relatedComponentIds = listOf("comp_thermistor", "comp_pcb_module"),
      ),
      ManualBook(
        id = "mb_freon_leak",
        title = "Manual Book: Cek Bocor Pipa, Vakum & Isi Freon",
        subtitle = "Prosedur standar pengisian refrigerant R32 & R410A yang aman dan akurat.",
        unitLocation = "Jalur Pipa & Kran Outdoor",
        estimatedMinutes = 60,
        applicableBrands = AcBrand.entries,
        tools = listOf("Manifold Gauge R32/R410A", "Pompa Vakum", "Tang Ampere", "Timbangan Digital", "Kunci Inggris & Sabun Busa"),
        safetyNotes =
          listOf(
            "R32 bertekanan tinggi (~1.6x R22) dan termasuk kategori A2L. Pastikan sirkulasi udara baik dan tidak ada api terbuka.",
            "Jangan pernah mencampur jenis freon (misalnya R32 dicampur R410A atau R22).",
            "WAJIB melakukan pemvakuman sebelum mengisi freon baru agar uap air tidak membeku di pipa kapiler.",
          ),
        specs =
          listOf(
            "Tekanan Kerja R32 (Running)" to "140 – 160 PSI (Ampere sesuai nameplate)",
            "Tekanan Kerja R410A (Running)" to "125 – 150 PSI",
            "Tekanan Kerja R22 (AC Lama)" to "65 – 80 PSI",
            "Target Vakum Sistem" to "-30 inHg / 500 Micron (15–20 menit)",
          ),
        steps =
          listOf(
            ManualStep(
              1,
              "Cek Tanda Oli & Uji Busa Sabun di Sambungan Flare",
              "Periksa area neple kuningan indoor dan kran 2-way/3-way outdoor. Bercak oli berminyak menandakan titik kebocoran gas freon.",
              specHighlight = "Kencangkan flare nut atau buat ulang bibir flaring jika retak.",
            ),
            ManualStep(
              2,
              "Pasang Manifold Gauge pada Pentil Servis (Kran Besar)",
              "Buka tutup pentil servis pada pipa hisap (pipa besar), pasang selang biru manifold. Nyalakan AC 10 menit dan baca tekanan serta arus ampere kompresor.",
              specHighlight = "Jika tekanan <100 PSI (R32) & pipa kecil ber-es = Freon kurang.",
            ),
            ManualStep(
              3,
              "Vakum Sistem Pipa (Wajib untuk Isi Penuh)",
              "Hubungkan selang kuning manifold ke pompa vakum. Nyalakan pompa 15–20 menit hingga jarum di -30 inHg, tutup kran manifold, diamkan 10 menit untuk cek apakah jarum naik (bocor).",
            ),
            ManualStep(
              4,
              "Isi Refrigerant Bertahap Sesuai Berat & Ampere",
              "Untuk R32/R410A, balikkan tabung (fase cair) saat mesin mati atau isi perlahan lewat timbangan gram sesuai label unit outdoor. Pantau Tang Ampere agar tidak melebihi batas RLA/Max Current.",
              caution = "Kelebihan freon membuat ampere melonjak dan kompresor cepat rusak!",
            ),
          ),
        relatedComponentIds = listOf("comp_refrigerant_valve"),
      ),
      ManualBook(
        id = "mb_compressor_fan",
        title = "Manual Book: Diagnosa Kompresor & Fan Outdoor",
        subtitle = "Pengukuran lilitan spul C-S-R / U-V-W kompresor, pengecekan overload, dan motor fan condenser.",
        unitLocation = "Unit Outdoor",
        estimatedMinutes = 50,
        applicableBrands = AcBrand.entries,
        tools = listOf("Multimeter Digital", "Tang Ampere", "Obeng (+)", "Kunci Pas"),
        safetyNotes =
          listOf(
            "Pastikan MCB mati total sebelum membuka penutup terminal kompresor.",
            "Jangan menyentuh pipa tekan (pipa kecil) saat kompresor baru saja berjalan karena suhunya bisa mencapai >85°C.",
          ),
        specs =
          listOf(
            "Tahanan Spul Non-Inverter" to "C-R + C-S = S-R (tidak boleh short ke bodi)",
            "Tahanan Spul Inverter BLDC" to "U-V = V-W = U-W (seimbang ±1–3 Ω)",
            "Isolasi ke Ground/Bodi" to "Harus 'OL' (Tak terhingga Ω)",
          ),
        steps =
          listOf(
            ManualStep(
              1,
              "Periksa Putaran Kipas Condenser Outdoor",
              "Saat outdoor menyala, amati putaran kipas. Jika kipas tidak berputar atau putarannya sangat pelan/seret, panas tidak terbuang dan kompresor akan mati akibat thermal overload.",
            ),
            ManualStep(
              2,
              "Cek Klixon Overload (Tipe Non-Inverter)",
              "Buka tutup terminal plastik di atas/samping kompresor. Ukur kontinuitas saklar overload bulat. Pada suhu normal (<50°C), overload harus terhubung (0 Ω).",
            ),
            ManualStep(
              3,
              "Ukur Tahanan Lilitan Terminal Kompresor",
              "Cabut semua kabel dari 3 pin kompresor. Ukur nilai Ω antar ketiga pin (C-S-R atau U-V-W) lalu ukur masing-masing pin ke pipa tembaga/bodi kompresor (ground).",
              caution = "Jika salah satu pin terhubung ke bodi (ada nilai Ω / bunyi beep), kompresor dipastikan SHORT dan wajib diganti!",
            ),
            ManualStep(
              4,
              "Ukur Arus Start & Running dengan Tang Ampere",
              "Jepitkan tang ampere pada satu kabel fasa (L) saat kompresor mulai berjalan. Jika arus langsung melonjak hingga 3–5x ampere normal lalu MCB turun, rotor kompresor macet.",
            ),
          ),
        relatedComponentIds = listOf("comp_compressor", "comp_fan_outdoor"),
      ),
      ManualBook(
        id = "mb_indoor_blower",
        title = "Manual Book: Bongkar Blower, Bearing & Motor Swing",
        subtitle = "Langkah mengatasi suara berdecit indoor, angin tidak rata, serta perbaikan daun swing & receiver remote.",
        unitLocation = "Unit Indoor",
        estimatedMinutes = 40,
        applicableBrands = AcBrand.entries,
        tools = listOf("Obeng (+)", "Kunci L 2.5mm / 3mm", "Pelumas/Grease Bearing", "Kamera HP"),
        safetyNotes =
          listOf(
            "Matikan listrik MCB sebelum melepas cover indoor atau menyentuh soket motor swing & receiver.",
            "Catat posisi baut pengunci as blower agar baling-baling tidak miring saat dipasang kembali.",
          ),
        specs =
          listOf(
            "Tegangan Motor Swing Stepper" to "12V DC (5-Pin) atau 5V DC",
            "Tegangan Sensor IR Receiver" to "5V DC (VCC - GND - IR)",
            "Cek Remote Cepat" to "Arahkan LED remote ke kamera HP sambil tekan tombol",
          ),
        steps =
          listOf(
            ManualStep(
              1,
              "Uji Sinyal Remote dengan Kamera Ponsel",
              "Buka aplikasi kamera HP, arahkan lampu kecil ujung remote ke lensa, lalu tekan tombol ON. Jika menyala ungu berkedip di layar HP, remote normal dan kerusakan ada di Receiver Indoor.",
              specHighlight = "Remote normal = sinar ungu terlihat di kamera HP.",
            ),
            ManualStep(
              2,
              "Lepas Cover Bodi & Motor Swing",
              "Lepas sirip daun swing perlahan dari pengait tengahnya dulu agar tidak patah. Buka sekrup motor swing (umumnya di sebelah kanan bawah) dan cek apakah as putihnya aus/berputar kosong.",
            ),
            ManualStep(
              3,
              "Kendurkan Baut As Blower & Angkat Evaporator Kiri",
              "Putar roda blower perlahan hingga lubang baut kunci L terlihat di sisi kanan. Kendurkan baut L, buka 2 sekrup dudukan kiri evaporator, angkat sedikit sisi kiri evaporator lalu tarik blower keluar.",
            ),
            ManualStep(
              4,
              "Bersihkan Sirip Blower & Lumasi / Ganti Karet Bearing",
              "Sikat seluruh kerak debu di sirip blower. Periksa bantalan karet hitam (bushing) di ujung kiri blower; bersihkan dan beri sedikit grease silikon atau ganti baru jika sudah longgar/aus.",
            ),
          ),
        relatedComponentIds = listOf("comp_blower_indoor", "comp_swing_receiver"),
      ),
    )
}
