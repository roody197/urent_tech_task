package urent.tech.task.domain.formatter

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols

private val groupedNumberFormat = DecimalFormat(
    "#,###",
    DecimalFormatSymbols().apply { groupingSeparator = '\u00A0' },
)

fun Long.formatWithSpaces(): String = groupedNumberFormat.format(this)
