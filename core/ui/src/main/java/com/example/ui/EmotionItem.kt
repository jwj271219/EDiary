package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.example.model.Emotion
import androidx.compose.ui.Modifier
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.size
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import com.example.model.EmotionCategory
import com.example.style.theme.AppTheme
import com.example.style.icon.AppIcons
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.background
import androidx.compose.ui.draw.clip
import androidx.compose.ui.Alignment
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.border

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun EmotionItem(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    emotion: Emotion,
    onLongClick: () -> Unit = {},
    selected: Boolean = false,
){
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally,
        ){
            Box(modifier =
                modifier
                    .combinedClickable(
                        onClick = onClick,
                        onLongClick = onLongClick,
                    )
                    .size(52.dp)
                    .clip(RoundedCornerShape(8.dp),)
                    .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(8.dp),)
                    .background(
                        if (selected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surface
                    )
            ){
                Icon(
                    painter = painterResource(emotion.image),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Text(
                text = emotion.name,
                style = MaterialTheme.typography.bodySmall,
            )
        }
}





@Preview
@Composable
private fun EmotionItemPreview() {
    AppTheme {
        EmotionItem(
            emotion = Emotion(
                emotionId = 1,
                name = "기쁨",
                image = AppIcons.add,
                category = EmotionCategory.Positive,
                isActive = true,
                synced = true
            ),
            onClick = {},
            selected = false,
        )
    }
}