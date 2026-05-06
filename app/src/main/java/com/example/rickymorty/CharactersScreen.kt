package com.example.rickymorty

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.rickymorty.CharacterTabs.CHARACTERS
import com.example.rickymorty.model.CharactersViewModel
import com.example.rickymorty.ui.CharactersState

const val MAXLINES = 1

object CharacterTabs {
    const val CHARACTERS = 0
    const val LOCATIONS = 1
    const val EPISODES = 2
}
private const val STRING = ""
@Composable
fun CharactersScreen(
    viewModel: CharactersViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedTab by remember { mutableIntStateOf(CHARACTERS) }
    var filterValue by remember { mutableStateOf(STRING) }
    Scaffold(
        topBar = {
            CharactersTopBar(
                selectedTab = selectedTab,
                filterValue = filterValue,
                onLogoClick = {
                    selectedTab = CHARACTERS
                    filterValue = STRING
                }
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            when (selectedTab) {
                CharacterTabs.CHARACTERS -> {
                    CharactersList(
                        viewModel = viewModel,
                        onLocationClick = { locationName ->
                            filterValue = locationName
                            selectedTab = CharacterTabs.LOCATIONS
                        },
                        onEpisodeClick = { episodeName ->
                            filterValue = episodeName
                            selectedTab = CharacterTabs.EPISODES
                        }
                    )
                }
                CharacterTabs.LOCATIONS -> PlaceholderScreen(
                    stringResource(id = R.string.title_locations, filterValue)
                )
                CharacterTabs.EPISODES -> PlaceholderScreen(
                    stringResource(id = R.string.title_episodes, filterValue)
                )
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersTopBar(
    selectedTab: Int,
    filterValue: String,
    onLogoClick: () -> Unit
) {
    val displayTitle = getTopBarTitle(selectedTab, filterValue)
    Surface(

    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp)
        ) {
            IconButton(
                onClick = onLogoClick,
                modifier = Modifier
                    .padding(start = 8.dp)
                    .width(160.dp)
                    .height(70.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.logo_rick),
                    contentDescription = "Logo",
                    tint = Color.Unspecified,
                    modifier = Modifier.fillMaxSize()
                )
            }
            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                thickness = 4.dp,
                color = colorResource(id = R.color.black)
            )
            Text(
                text = displayTitle,
                modifier = Modifier.padding(start = 20.dp, bottom = 12.dp, top = 4.dp),
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                maxLines = MAXLINES,
                color = colorResource(id = R.color.black)
            )
        }
    }
}
@Composable
private fun getTopBarTitle(selectedTab: Int, filterValue: String): String {
    return when (selectedTab) {
        CharacterTabs.LOCATIONS -> stringResource(id = R.string.title_locations, filterValue)
        CharacterTabs.EPISODES -> stringResource(id = R.string.title_episodes, filterValue)
        else -> stringResource(id = R.string.title_characters)
    }
}
@Composable
fun CharactersTabs(
    selectedTab: Int,
    tabTitles: List<String>,
    onTabSelected: (Int) -> Unit
) {
    TabRow(selectedTabIndex = selectedTab) {
        tabTitles.forEachIndexed { index, title ->
            Tab(
                selected = selectedTab == index,
                onClick = { onTabSelected(index) },
                text = { Text(text = title) }
            )
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersList(
    viewModel: CharactersViewModel,
    onLocationClick: (String) -> Unit,
    onEpisodeClick: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val refreshState = rememberPullToRefreshState()

    PullToRefreshBox(
        state = refreshState,
        isRefreshing = uiState is CharactersState.Loading,
        onRefresh = { viewModel.retryFetch() },
        modifier = Modifier.fillMaxSize()
    ) {
        when (val state = uiState) {
            is CharactersState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(),contentAlignment = Alignment.Center){}
            }
            is CharactersState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    items(state.characterBOS) { character ->
                        CharacterCard(
                            characterBO = character,
                            onLocationClick = onLocationClick,
                            onEpisodeClick = onEpisodeClick
                        )
                    }
                }
            }
            is CharactersState.Error -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillParentMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            ErrorView(message = state.message)
                        }
                    }
                }
            }
        }
    }
}
@Composable
fun ErrorView(
    message: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(id = R.drawable.conection),
            contentDescription = null,
            modifier = Modifier.size(120.dp),
            tint = Color.Unspecified
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = stringResource(id = R.string.network_error),
            textAlign = TextAlign.Center,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(id = R.color.blue),
            lineHeight = 40.sp
        )
    }
}

@Composable
fun PlaceholderScreen(tabTitle: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = stringResource(id = R.string.coming_soon, tabTitle))
    }
}