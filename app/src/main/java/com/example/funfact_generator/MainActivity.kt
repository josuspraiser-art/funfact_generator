package com.example.funfact_generator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.funfact_generator.ui.theme.Funfact_generatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Funfact_generatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FunFactScreen(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

private val FunFacts = listOf(
    "Honey never spoils. You can theoretically eat 3,000-year-old honey.",
    "Bananas are berries, but strawberries aren't.",
    "A day on Venus is longer than a year on Venus.",
    "Wombat poop is cube-shaped, which stops it from rolling away.",
    "The first computer bug was an actual real moth trapped in a relay.",
    "Octopuses have three hearts and blue blood.",
    "Sudan has more pyramids than any other country, including Egypt.",
    "The total weight of all the ants on Earth is roughly equal to all humans.",
    "Shortest commercial flight in the world lasts only 57 seconds.",
    "Scotland has 421 words for 'snow'."
)

@Composable
fun FunFactScreen(
    modifier: Modifier = Modifier,
    facts: List<String> = FunFacts
) {
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (facts.isEmpty()) {
            Text(
                text = "No facts available",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center
            )
        } else {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .wrapContentHeight(Alignment.CenterVertically),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = facts[currentIndex],
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(24.dp)
                        .fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { if (currentIndex > 0) currentIndex-- },
                    enabled = currentIndex > 0
                ) {
                    Text("Previous")
                }

                Text(
                    text = "${currentIndex + 1} / ${facts.size}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Button(
                    onClick = { if (currentIndex < facts.size - 1) currentIndex++ },
                    enabled = currentIndex < facts.size - 1
                ) {
                    Text("Next")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FunFactScreenPreview() {
    Funfact_generatorTheme {
        FunFactScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun FunFactScreenEmptyPreview() {
    Funfact_generatorTheme {
        FunFactScreen(facts = emptyList())
    }
}