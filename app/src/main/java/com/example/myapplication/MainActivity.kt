package com.example.myapplication

import android.R
import android.annotation.SuppressLint
import android.content.res.Configuration.UI_MODE_TYPE_WATCH
import android.graphics.Paint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.captionBarPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.layout.FirstBaseline
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextLayoutInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.PermissionChecker
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlin.math.round

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ConverterChanger()
                }
            }
        }
    }
}

@Composable
fun Hello(name: String?, modifier: Modifier = Modifier) {
    var text = ""
    text = when(name) {
        null -> "Name is not declared!"
        else -> "Hello, $name!"
    }

    Text(
        text = text,
        modifier = modifier,
        fontSize = 30.sp
    )
}

@Composable
fun Task5(){
    Column(
        modifier = Modifier.fillMaxSize()
            .padding(40.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SelectionContainer(
        ) {
            Text(
                text = "This text is selectable!!",
                fontSize = 40.sp,
                textAlign = TextAlign.Center,
                lineHeight = 40.sp
            )
        }
    }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.background(Color.Gray)
                .height(100.dp)
                .fillMaxSize()
            ) {

        }
    }

}

@Preview(
    showSystemUi = true,
)
@Composable
fun Task5Preview() {
    Task5()
}

@Composable
fun PrintText(text: String, modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = text,
            modifier = modifier.background(color = Color.Green)
                .padding(5.dp),
            fontSize = 24.sp,
            lineHeight = 25.sp,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Left,
            color = Color.Black,
            maxLines = 5,
            overflow = TextOverflow.Ellipsis,
            softWrap = true,
            textDecoration = TextDecoration.Underline
        )
    }
}
@Composable
fun ConverterChanger() {

    var inputValue by rememberSaveable() { mutableStateOf("") }
    var isDropdownOpen by rememberSaveable() { mutableStateOf(false) }
    var textOnSelectBtn by remember { mutableStateOf("select") }
    var rate by remember { mutableDoubleStateOf(1.0) }
    var result by remember { mutableDoubleStateOf(0.0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Currency Changer",
            fontSize = 42.sp
        )

        //<editor-fold desc="Input Value">
        OutlinedTextField(
            value = inputValue,
            label = { Text("Enter amount in EURO") },
            onValueChange = {
                inputValue = it
            },
            modifier = Modifier.width(290.dp)
        )
        //</editor-fold>

        Spacer(modifier = Modifier.height(7.dp))

        Row {

            Box {
                //<editor-fold desc="SELECT BTN">
                Button(
                    onClick = { isDropdownOpen = !isDropdownOpen },
                    modifier = Modifier.padding(5.dp)
                        .shadow(6.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(2.dp, Color.DarkGray)
                ) {
                    Text(
                        text = textOnSelectBtn,
                        modifier = Modifier.padding(7.dp)
                    )
                    Icon(
                        Icons.Default.ArrowDropDown,
                        contentDescription = null
                    )
                }
                //</editor-fold>

                //<editor-fold desc="DROPDOWN MENU">
                DropdownMenu(
                    expanded = isDropdownOpen,
                    onDismissRequest = { isDropdownOpen = false },
                    modifier = Modifier.width(140.dp)
                ) {
                    DropdownMenuItem(
                        text = {
                            Text("USD - 1.15")
                        },
                        onClick = {
                            isDropdownOpen = false
                            textOnSelectBtn = "USD - 1.15"
                            rate = 1.15
                        }
                    )
                    DropdownMenuItem(
                        text = {
                            Text("RUB - 107.15")
                        },
                        onClick = {
                            isDropdownOpen = false
                            textOnSelectBtn = "RUB - 107.15"
                            rate = 107.15
                        }
                    )
                    DropdownMenuItem(
                        text = {
                            Text("KZH - 214.65")
                        },
                        onClick = {
                            isDropdownOpen = false
                            textOnSelectBtn = "KZH - 214.65"
                            rate = 214.65
                        }
                    )
                }
                //</editor-fold>
            }

            Spacer(modifier = Modifier.width(2.dp))

            Box {
                //<editor-fold desc="SELECT2 BTN">
                Button(
                    onClick = {},
                    modifier = Modifier.padding(5.dp)
                        .shadow(6.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(2.dp, Color.DarkGray)
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null
                    )

                    Text(
                        "Select_2",
                        modifier = Modifier.padding(7.dp)
                        )
                }
                //</editor-fold>
            }

        }

        Row {

            val context = LocalContext.current

            //<editor-fold desc="Calculate Button">
            Button(
                onClick = {
                    result = round(inputValue.toDouble()*rate*100) / 100.0
                    Toast.makeText(
                        context,
                        "There is $result!",
                        Toast.LENGTH_SHORT
                        ).show()
                },
                modifier = Modifier.padding(0.dp)
                    .shadow(6.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(2.dp, Color.DarkGray)
            ) {
                Text(
                    "Calculate it",
                    modifier = Modifier.padding(7.dp)
                )
            }
            //</editor-fold>

        }
        Spacer(modifier = Modifier.height(20.dp))
        Box(
            modifier = Modifier.background(
                color = Color.Blue,
                shape = RoundedCornerShape(16.dp))
                .heightIn(min = 60.dp)
                .widthIn(min = 160.dp)
                .border(
                    width = 2.dp,
                    color = Color.DarkGray,
                    shape = RoundedCornerShape(16.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Result: $result",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )
        }
    }

}

@Preview(
    showBackground = true,
    showSystemUi = true,
)
@Composable
fun ConverterChangerPreview() {
    ConverterChanger()
}

@Preview(
    name = "Portrait",
    showSystemUi = true
)
@Composable
fun PrintTextPreview() {
    MyApplicationTheme {
        val resource = "Jetpack Compose — это современный набор инструментов для создания " +
                "пользовательского интерфейса (UI) на Android, разработанный Google"
        PrintText(resource)
    }
}

//@Preview(
//    name = "Landscape",
//    showSystemUi = true,
//)
//@Composable
//fun HelloPreviewLandscape() {
//    MyApplicationTheme {
//        Hello(null)
//    }
//}
//
//@Preview(
//    name = "Round",
//    showSystemUi = true
//)
//@Composable
//fun HelloPreviewRound() {
//    MyApplicationTheme {
//        Hello(null)
//    }
//}