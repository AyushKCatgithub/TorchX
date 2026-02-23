package com.heptdi.torchx.model

import android.content.Context
import android.hardware.camera2.CameraCharacteristics
import android.hardware.camera2.CameraManager
import android.os.Build

class FlashlightController(context: Context) {

    private val cameraManager =
        context.getSystemService(Context.CAMERA_SERVICE) as CameraManager

    private val cameraId: String? =
        cameraManager.cameraIdList.firstOrNull { id ->
            val characteristics = cameraManager.getCameraCharacteristics(id)
            val hasFlash = characteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
            val isBackFacing = characteristics.get(CameraCharacteristics.LENS_FACING) ==
                    CameraCharacteristics.LENS_FACING_BACK
            hasFlash && isBackFacing
        }

    val maxStrengthLevel: Int? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            cameraId?.let {
                val characteristics = cameraManager.getCameraCharacteristics(it)
                characteristics.get(CameraCharacteristics.FLASH_INFO_STRENGTH_MAXIMUM_LEVEL)
            }
        } else {
            null
        }

    fun turnOn() {
        cameraId?.let {
            cameraManager.setTorchMode(it, true)
        }
    }

    fun setStrength(level: Int) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && maxStrengthLevel != null) {
            cameraId?.let {
                try {
                    cameraManager.turnOnTorchWithStrengthLevel(it, level)
                } catch (e: Exception) {
                    turnOn()
                }
            }
        } else {
            turnOn()
        }
    }

    fun turnOff() {
        cameraId?.let {
            cameraManager.setTorchMode(it, false)
        }
    }
}