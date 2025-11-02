package com.example.estiam_kjoissaint.ui.components

import android.widget.Toast
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.estiam_kjoissaint.ui.theme.Estiam_KJoissaintTheme

@Composable
fun AppToastButton(
    label: String, 
    message: String
) {
  val context = LocalContext.current
  Button(
      onClick = {  
          Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
      }
  ) {
      Text(text = label)
  }  
}

@Preview(showBackground = true)
@Composable
fun AppToastButtonPreview(){
    Estiam_KJoissaintTheme {
    AppToastButton(
        label = "Karl",
        message = "123 test"
    )
    }
}