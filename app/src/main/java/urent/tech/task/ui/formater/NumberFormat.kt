package urent.tech.task.ui.formater

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols

private val groupedNumberFormat = DecimalFormat(
    "#,###",
    DecimalFormatSymbols().apply { groupingSeparator = '\u00A0' },
)

fun Long.formatWithSpaces(): String = groupedNumberFormat.format(this)
