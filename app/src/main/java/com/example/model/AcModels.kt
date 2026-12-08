package com.example.model

enum class AcBrand(
  val displayName: String,
  val originCountry: String,
  val inverterSeriesName: String,
  val refrigerantTypical: String,
  val officialCodeHint: String,
) {
  DAIKIN(
    displayName = "Daikin",
    originCountry = "Jepang",
    inverterSeriesName = "Flash Inverter / FTKQ / FTKC",
    refrigerantTypical = "R32",
    officialCodeHint = "Tahan tombol CANCEL 5 detik di remote hingga bunyi 'bip' untuk cek kode error.",
  ),
  PANASONIC(
    displayName = "Panasonic",
    originCountry = "Jepang",
    inverterSeriesName = "Si-Biru / Inverter Eolia / CS-PU",
    refrigerantTypical = "R32",
    officialCodeHint = "Tekan tombol CHECK (lubang jarum) pada remote 5 detik, tekan panah atas/bawah hingga bunyi panjang.",
  ),
  LG(
    displayName = "LG",
    originCountry = "Korea Selatan",
    inverterSeriesName = "DualCool / ThinQ Inverter",
    refrigerantTypical = "R32",
    officialCodeHint = "Kode error CH langsung tampil di panel LED unit indoor atau jumlah kedipan lampu.",
  ),
  SHARP(
    displayName = "Sharp",
    originCountry = "Jepang",
    inverterSeriesName = "J-Tech Inverter / Plasmacluster",
    refrigerantTypical = "R32",
    officialCodeHint = "Periksa pola kedipan lampu Timer (oranye) & Power (hijau), atau mode diagnostik AUX.",
  ),
  SAMSUNG(
    displayName = "Samsung",
    originCountry = "Korea Selatan",
    inverterSeriesName = "WindFree / Digital Inverter",
    refrigerantTypical = "R32 / R410A",
    officialCodeHint = "Kode E1 / C1 / P1 tampil di layar LED atau kombinasi kedipan Operation & Timer LED.",
  ),
  GREE(
    displayName = "Gree",
    originCountry = "Tiongkok",
    inverterSeriesName = "F1 / G-Tech / MOO5 Inverter",
    refrigerantTypical = "R32",
    officialCodeHint = "Kode huruf + angka (E1, F0, H6, U8) muncul langsung pada layar temperatur indoor.",
  ),
  MITSUBISHI(
    displayName = "Mitsubishi",
    originCountry = "Jepang",
    inverterSeriesName = "Mr. Slim / Kirigamine Inverter",
    refrigerantTypical = "R32 / R410A",
    officialCodeHint = "Hitung jumlah kedipan lampu Run/Operation (interval 0.5 detik) sebelum jeda 2.5 detik.",
  ),
  POLYTRON(
    displayName = "Polytron",
    originCountry = "Indonesia",
    inverterSeriesName = "Neuva Ice / Smart Neuva",
    refrigerantTypical = "R32 / R410A",
    officialCodeHint = "Kode E0–E6 / F1–F4 muncul langsung pada display digital cover depan indoor.",
  ),
}

enum class AcSystemType(val label: String) {
  ALL("Semua Tipe"),
  NON_INVERTER("Standar / Non-Inverter"),
  INVERTER("Inverter"),
}

enum class SymptomCategory(val title: String) {
  COOLING("Dingin & Aliran Udara"),
  WATER_ICE("Air Bocor & Bunga Es"),
  SOUND_VIBRATION("Suara & Getaran"),
  POWER_ERROR("Listrik & Kode Error"),
  AIR_ODOR("Bau & Kebersihan"),
}

enum class RepairActionType(val label: String, val shortBadge: String) {
  REPLACE("Perlu Diganti Baru", "Ganti Komponen"),
  REPAIR_CLEAN("Bisa Diperbaiki / Servis", "Perbaiki / Cuci"),
  INSPECT_REFILL("Cek Kebocoran & Isi Ulang", "Cek & Isi Ulang"),
}

enum class ComponentVisualType {
  PHOTO_CAPACITOR,
  PHOTO_EVAPORATOR,
  PHOTO_PCB_THERMISTOR,
  PHOTO_COMPRESSOR_FAN,
  DIAGRAM_DRAIN_PIPE,
  DIAGRAM_BLOWER_WHEEL,
  DIAGRAM_FREON_VALVE,
  DIAGRAM_FILTER_SWING,
}

data class AcSymptom(
  val id: String,
  val title: String,
  val description: String,
  val category: SymptomCategory,
  val applicableTypes: List<AcSystemType> = listOf(AcSystemType.NON_INVERTER, AcSystemType.INVERTER),
)

data class BrandPartInfo(
  val brand: AcBrand,
  val partCode: String,
  val partBrandNote: String,
  val specDetail: String,
)

data class AcComponent(
  val id: String,
  val name: String,
  val unitLocation: String,
  val actionType: RepairActionType,
  val visualType: ComponentVisualType,
  val summary: String,
  val repairVsReplaceGuide: String,
  val difficulty: String,
  val estimatedTime: String,
  val toolsNeeded: List<String>,
  val safetyWarning: String,
  val symptomWeights: Map<String, Int>,
  val inverterOnly: Boolean = false,
  val nonInverterPrimary: Boolean = false,
  val brandParts: List<BrandPartInfo>,
  val recommendedSparepartBrands: List<String>,
  val manualBookId: String,
)

data class BrandErrorCode(
  val id: String,
  val brand: AcBrand,
  val code: String,
  val meaning: String,
  val actionHint: String,
  val componentId: String,
  val manualBookId: String,
)

data class ManualStep(
  val stepNumber: Int,
  val title: String,
  val instruction: String,
  val specHighlight: String? = null,
  val caution: String? = null,
)

data class ManualBook(
  val id: String,
  val title: String,
  val subtitle: String,
  val unitLocation: String,
  val estimatedMinutes: Int,
  val applicableBrands: List<AcBrand>,
  val tools: List<String>,
  val safetyNotes: List<String>,
  val specs: List<Pair<String, String>>,
  val steps: List<ManualStep>,
  val relatedComponentIds: List<String>,
)

data class DiagnosedResult(
  val component: AcComponent,
  val matchScorePercent: Int,
  val matchedSymptoms: List<AcSymptom>,
  val reasoning: String,
)
