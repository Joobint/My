import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.my.Video
import com.example.my.VideoCard
import com.example.my.VideoCategory

@Composable
fun CategoryRow(
    category: VideoCategory,
    onFocus: (Video) -> Unit,
    onClick: (Video) -> Unit
) {

    Column {

        Text(
            text = category.name,
            color = Color.White,
            modifier = Modifier.padding(10.dp)
        )

        LazyRow {

            items(category.videos) { video ->

                VideoCard(
                    video = video,
                    onFocus = onFocus,
                    onClick = onClick
                )
            }
        }
    }
}