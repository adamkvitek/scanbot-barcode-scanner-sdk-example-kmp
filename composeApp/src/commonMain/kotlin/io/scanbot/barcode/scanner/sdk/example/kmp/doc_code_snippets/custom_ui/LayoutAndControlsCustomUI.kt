package io.scanbot.barcode.scanner.sdk.example.kmp.doc_code_snippets.custom_ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import io.scanbot.sdk.compose.barcode.CameraZoomRange
import io.scanbot.sdk.compose.barcode.ui.BarcodeScannerCustomUI
import io.scanbot.sdk.kmp.ui_v2.common.configuration.CameraModule

/*
    NOTE: this snippet of code is to be used only as a part of the website documentation.
    This code is not intended for any use outside of the support of documentation by Scanbot SDK GmbH employees.
*/

@Composable
fun CustomUiScannerInLayout() {
    // @Tag("Place the scanner in a layout")
    var lastBarcode by remember { mutableStateOf("Nothing scanned yet") }
    Column(Modifier.fillMaxSize()) {
        Text("Scan the code on the package", Modifier.padding(16.dp))
        // The camera preview fills the space that the modifier gives it.
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxWidth().height(260.dp),
            onBarcodesDetected = { barcodes ->
                barcodes.firstOrNull()?.let { lastBarcode = it.text }
            })
        Text(lastBarcode, Modifier.padding(16.dp))
    }
    // @EndTag("Place the scanner in a layout")
}

@Composable
fun CustomUiButtonsBelowPreview() {
    // @Tag("Add buttons below the camera preview")
    var flashEnabled by remember { mutableStateOf(false) }
    var detectionEnabled by remember { mutableStateOf(true) }
    Column(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            // Takes the height that the row of buttons leaves free.
            modifier = Modifier.fillMaxWidth().weight(1f),
            flashEnabled = flashEnabled,
            detectionEnabled = detectionEnabled,
            onBarcodesDetected = { barcodes ->
                // Handle detected barcodes
            })
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { flashEnabled = !flashEnabled }) {
                Text(if (flashEnabled) "Flash off" else "Flash on")
            }
            Button(onClick = { detectionEnabled = !detectionEnabled }) {
                Text(if (detectionEnabled) "Pause" else "Resume")
            }
        }
    }
    // @EndTag("Add buttons below the camera preview")
}

@Composable
fun CustomUiPauseAfterResult() {
    // @Tag("Pause scanning after a result")
    var scannedText by remember { mutableStateOf<String?>(null) }
    Column(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxWidth().weight(1f),
            // The camera preview keeps running. Only the recognition stops.
            detectionEnabled = scannedText == null,
            onBarcodesDetected = { barcodes ->
                barcodes.firstOrNull()?.let { scannedText = it.text }
            })
        scannedText?.let { text ->
            Text("Scanned: $text", Modifier.padding(16.dp))
            // Recognition resumes when the user confirms.
            Button(onClick = { scannedText = null }, modifier = Modifier.padding(16.dp)) {
                Text("Scan next")
            }
        }
    }
    // @EndTag("Pause scanning after a result")
}

@Composable
fun CustomUiZoomButton() {
    // @Tag("Zoom in with a button")
    var zoomedIn by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxWidth().weight(1f),
            // The zoom factors that cameraZoomFactor can select. The default range is 1 to 12.
            cameraZoomRange = CameraZoomRange(minZoom = 1.0, maxZoom = 4.0),
            // 0 selects minZoom and 1 selects maxZoom of the range.
            cameraZoomFactor = if (zoomedIn) 1.0f else 0.0f,
            onBarcodesDetected = { barcodes ->
                // Handle detected barcodes
            })
        Button(onClick = { zoomedIn = !zoomedIn }, modifier = Modifier.padding(16.dp)) {
            Text(if (zoomedIn) "Zoom 1x" else "Zoom 4x")
        }
    }
    // @EndTag("Zoom in with a button")
}

@Composable
fun CustomUiSwitchCamera() {
    // @Tag("Switch between the front and back camera")
    var frontCamera by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize()) {
        BarcodeScannerCustomUI(
            modifier = Modifier.fillMaxWidth().weight(1f),
            // BACK is the default. The scanner switches the camera while it runs.
            cameraModule = if (frontCamera) CameraModule.FRONT else CameraModule.BACK,
            onBarcodesDetected = { barcodes ->
                // Handle detected barcodes
            })
        Button(onClick = { frontCamera = !frontCamera }, modifier = Modifier.padding(16.dp)) {
            Text(if (frontCamera) "Back camera" else "Front camera")
        }
    }
    // @EndTag("Switch between the front and back camera")
}
