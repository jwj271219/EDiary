package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import com.example.style.icon.AppIcons
import androidx.compose.ui.tooling.preview.Preview
import com.example.style.theme.AppTheme
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.material3.Surface
import androidx.compose.ui.draw.rotate
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width

@Composable
fun CollapsableBar(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    buttonImage: Int,
    isFolded: Boolean = true,
    content: @Composable () -> Unit
){
    val foldedWidth = 50.dp
    val height = 44.dp
    val shape = RoundedCornerShape(8.dp)
    val shadowElevation = 4.dp

    Surface(
        shape = shape,
        shadowElevation = shadowElevation,
        modifier = modifier
            .then(
                if (isFolded)
                    Modifier
                        .size(width = foldedWidth, height = height)
                else
                    Modifier
                        .fillMaxWidth()
                        .height(height)
            )
    ){
        Row{
            Button(
                onClick = onClick,
                shape = shape,
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.onTertiary,
                ),
                modifier = Modifier
                    .fillMaxHeight()
                    .width(foldedWidth)
            ) {
                Row{
                    Icon(
                        painter = painterResource(buttonImage),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onTertiary,
                        modifier = Modifier
                            .size(height)
                            .background(Color.White)
                    )
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .height(height)
                            .weight(1f)
                    ) {
                        Icon(
                            painterResource(AppIcons.arrowFold),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier
                                .size(12.dp)
                                .rotate(if (!isFolded) 180f else 0f)
                        )
                    }
                }
            }
            if (!isFolded) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(1f)
                ) {
                    content()
                }
            }
        }
    }
}

@Preview
@Composable
private fun CollapsableBarPreView() {
    AppTheme {
        CollapsableBar(
            onClick = {},
            buttonImage = AppIcons.add,
            isFolded = false
        ) {
            Text("")
        }
    }
}