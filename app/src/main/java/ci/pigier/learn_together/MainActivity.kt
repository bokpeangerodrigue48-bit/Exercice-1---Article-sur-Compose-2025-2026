package ci.pigier.learn_together

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ci.pigier.learn_together.ui.theme.Learn_togetherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Learn_togetherTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GreetingText(
                        titre = stringResource(R.string.titre_text),
                        paragraph1 = stringResource(R.string.paragraph1_text),
                        paragraph2 = stringResource(R.string.paragraph2_text)
                    )
                }
            }
        }
    }
}

@Composable
fun GreetingText(
    titre: String,
    paragraph1: String,
    paragraph2: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
    ){
        // 1- Image occupant toute la largeur de l'écran
        Image(
            painter = painterResource(R.drawable.bg_compose_background),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )
        // 2- Premier Text : police 24sp, padding 16dp (haut, bas, début, fin)
        Text(
            text = titre,
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp)
        )
        // 3- Deuxième Text : police par défaut, padding 16dp (début, fin), alignement Justify
        Text(
            text = paragraph1,
            textAlign = TextAlign.Justify,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp),
                    style = LocalTextStyle.current.copy(letterSpacing = 0.sp)

        )
        // 4- Troisième Text : police par défaut, padding 16dp (haut, bas, début, fin), alignement Justify
        Text(
            text = paragraph2,
            textAlign = TextAlign.Justify,
            modifier = Modifier.padding(16.dp),
            style = LocalTextStyle.current.copy(letterSpacing = 0.sp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TextPreview() {
    Learn_togetherTheme {
        GreetingText(
            titre = stringResource(R.string.titre_text),
            paragraph1 = stringResource(R.string.paragraph1_text),
            paragraph2 = stringResource(R.string.paragraph2_text)
        )
    }
}