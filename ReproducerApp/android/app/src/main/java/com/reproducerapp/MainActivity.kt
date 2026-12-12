package com.reproducerapp

import android.app.Dialog
import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import androidx.core.view.WindowCompat
import com.facebook.react.ReactActivity
import com.facebook.react.ReactActivityDelegate
import com.facebook.react.ReactApplication
import com.facebook.react.defaults.DefaultReactActivityDelegate

class MainActivity : ReactActivity() {

  /**
   * Returns the name of the main component registered from JavaScript. This is used to schedule
   * rendering of the component.
   */
  override fun getMainComponentName(): String = "ReproducerApp"

  /**
   * Returns the instance of the [ReactActivityDelegate].
   */
  override fun createReactActivityDelegate(): ReactActivityDelegate =
      DefaultReactActivityDelegate(this, mainComponentName)

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    window.decorView.post { showDialogScreen() }
  }

  // As a brownfield app does: a React Native screen in a full-screen Dialog window whose status
  // bar icons are dark, over an Activity window whose status bar icons are light.
  private fun showDialogScreen() {
    val surface =
        (application as ReactApplication).reactHost!!.createSurface(this, "DialogScreen", null)
    surface.start()
    val dialog = Dialog(this, android.R.style.Theme_Material_Light_NoActionBar)
    dialog.setContentView(checkNotNull(surface.view))
    dialog.show()
    val dialogWindow = checkNotNull(dialog.window)
    dialogWindow.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
    dialogWindow.statusBarColor = Color.WHITE
    WindowCompat.getInsetsController(dialogWindow, dialogWindow.decorView)
        .isAppearanceLightStatusBars = true
  }
}
