package io.scanbot.barcode.scanner.sdk.example.kmp.doc_code_snippets.custom_ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.scanbot.sdk.compose.barcode.FinderViewConfiguration
import io.scanbot.sdk.compose.barcode.ui.BarcodeScannerCustomUI
import io.scanbot.sdk.kmp.barcode.BarcodeFormat
import io.scanbot.sdk.kmp.barcode.BarcodeFormatCommonConfiguration
import io.scanbot.sdk.kmp.barcode.BarcodeScannerConfiguration
import io.scanbot.sdk.kmp.geometry.AspectRatio
import io.scanbot.sdk.kmp.ui_v2.common.ScanbotColor
import io.scanbot.sdk.kmp.ui_v2.common.configuration.EdgeInsets

/*
    NOTE: this snippet of code is to be used only as a part of the website documentation.
    This code is not intended for any use outside of the support of documentation by Scanbot SDK GmbH employees.
*/

@Composable
fun CustomUiViewfinderOff() {
    // @Tag("Turn off the viewfinder")
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        // The viewfinder is on by default. The parameter doesn't accept null, so set enabled to false.
        finderConfiguration = FinderViewConfiguration(enabled = false),
        onBarcodesDetected = { barcodes ->
            // Handle detected barcodes
        })
    // @EndTag("Turn off the viewfinder")
}

@Composable
fun CustomUiViewfinderShape() {
    // @Tag("Change the viewfinder shape and insets")
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        finderConfiguration = FinderViewConfiguration(
            // Width to height. A wide viewfinder suits 1D barcodes. The default is 4:3.
            aspectRatio = AspectRatio(3.0, 1.0),
            // Minimum space around the viewfinder. The default is 10.
            insets = EdgeInsets(top = 40.0, left = 40.0, bottom = 40.0, right = 40.0),
        ),
        onBarcodesDetected = { barcodes ->
            // Handle detected barcodes
        })
    // @EndTag("Change the viewfinder shape and insets")
}

@Composable
fun CustomUiViewfinderColors() {
    // @Tag("Change the viewfinder colors")
    BarcodeScannerCustomUI(
        modifier = Modifier.fillMaxSize(),
        finderConfiguration = FinderViewConfiguration(
            // Colors are "#RRGGBBAA" strings. The last two digits set the opacity.
            lineColor = ScanbotColor("#FFC107FF"),
            lineWidth = 4,
            // Dark blue at 60 % opacity around the viewfinder.
            backgroundColor = ScanbotColor("#1A237E99"),
        ),
        onBarcodesDetected = { barcodes ->
            // Handle detected barcodes
        })
    // @EndTag("Change the viewfinder colors")
}

@Composable
fun CustomUiViewfinderForBarcodeType() {
    // @Tag("Match the viewfinder to the barcode type")
    var twoD by remember { mutableStateOf(false) }
    // A new object for each change. The scanner applies it while the camera runs.
    val finderConfiguration = remember(twoD) {
        FinderViewConfiguration(
            // Wide and flat for 1D barcodes, square for 2D codes.
            aspectRatio = if (twoD) AspectRatio(1.0, 1.0) else AspectRatio(3.0, 1.0),
        )
    }
    val scannerConfiguration = remember(twoD) {
        BarcodeScannerConfiguration(
            barcodeFormatConfigurations = listOf(
                BarcodeFormatCommonConfiguration(
                    formats = if (twoD) listOf(BarcodeFormat.QR_CODE) else listOf(BarcodeFormat.EAN_13)
                )
            )
        )
    }
    Column(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxWidth().weight(1f),
            scannerConfiguration = scannerConfiguration,
            finderConfiguration = finderConfiguration,
            onBarcodesDetected = { barcodes ->
                // Handle detected barcodes
            })
        Button(onClick = { twoD = !twoD }, modifier = Modifier.padding(16.dp)) {
            Text(if (twoD) "Scan 1D barcodes" else "Scan 2D codes")
        }
    }
    // @EndTag("Match the viewfinder to the barcode type")
}
