package com.reikakaeshi.minify.mod.ui.screens.home

import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.platform.LocalContext
import com.reikakaeshi.minify.compose.persist.PersistMapCleanup
import com.reikakaeshi.minify.compose.routing.RouteHandler
import com.reikakaeshi.minify.compose.routing.defaultStacking
import com.reikakaeshi.minify.compose.routing.defaultStill
import com.reikakaeshi.minify.compose.routing.defaultUnstacking
import com.reikakaeshi.minify.compose.routing.isStacking
import com.reikakaeshi.minify.compose.routing.isUnknown
import com.reikakaeshi.minify.compose.routing.isUnstacking
import com.reikakaeshi.minify.mod.Database
import com.reikakaeshi.minify.mod.R
import com.reikakaeshi.minify.mod.models.SearchQuery
import com.reikakaeshi.minify.mod.query
import com.reikakaeshi.minify.mod.ui.components.themed.Scaffold
import com.reikakaeshi.minify.mod.ui.screens.albumRoute
import com.reikakaeshi.minify.mod.ui.screens.artistRoute
import com.reikakaeshi.minify.mod.ui.screens.builtInPlaylistRoute
import com.reikakaeshi.minify.mod.ui.screens.builtinplaylist.BuiltInPlaylistScreen
import com.reikakaeshi.minify.mod.ui.screens.globalRoutes
import com.reikakaeshi.minify.mod.ui.screens.localPlaylistRoute
import com.reikakaeshi.minify.mod.ui.screens.localplaylist.LocalPlaylistScreen
import com.reikakaeshi.minify.mod.ui.screens.playlistRoute
import com.reikakaeshi.minify.mod.ui.screens.search.SearchScreen
import com.reikakaeshi.minify.mod.ui.screens.searchResultRoute
import com.reikakaeshi.minify.mod.ui.screens.searchRoute
import com.reikakaeshi.minify.mod.ui.screens.searchresult.SearchResultScreen
import com.reikakaeshi.minify.mod.ui.screens.settings.SettingsScreen
import com.reikakaeshi.minify.mod.ui.screens.settingsRoute
import com.reikakaeshi.minify.mod.utils.homeScreenTabIndexKey
import com.reikakaeshi.minify.mod.utils.pauseSearchHistoryKey
import com.reikakaeshi.minify.mod.utils.preferences
import com.reikakaeshi.minify.mod.utils.rememberPreference

@ExperimentalFoundationApi
@ExperimentalAnimationApi
@Composable
fun HomeScreen(onPlaylistUrl: (String) -> Unit) {
    val saveableStateHolder = rememberSaveableStateHolder()

    PersistMapCleanup("home/")

    RouteHandler(
        listenToGlobalEmitter = true,
        transitionSpec = {
            when {
                isStacking -> defaultStacking
                isUnstacking -> defaultUnstacking
                isUnknown -> when {
                    initialState.route == searchRoute && targetState.route == searchResultRoute -> defaultStacking
                    initialState.route == searchResultRoute && targetState.route == searchRoute -> defaultUnstacking
                    else -> defaultStill
                }

                else -> defaultStill
            }
        }
    ) {
        globalRoutes()

        settingsRoute {
            SettingsScreen()
        }

        localPlaylistRoute { playlistId ->
            LocalPlaylistScreen(
                playlistId = playlistId ?: error("playlistId cannot be null")
            )
        }

        builtInPlaylistRoute { builtInPlaylist ->
            BuiltInPlaylistScreen(
                builtInPlaylist = builtInPlaylist
            )
        }

        searchResultRoute { query ->
            SearchResultScreen(
                query = query,
                onSearchAgain = {
                    searchRoute(query)
                }
            )
        }

        searchRoute { initialTextInput ->
            val context = LocalContext.current

            SearchScreen(
                initialTextInput = initialTextInput,
                onSearch = { query ->
                    pop()
                    searchResultRoute(query)

                    if (!context.preferences.getBoolean(pauseSearchHistoryKey, false)) {
                        query {
                            Database.insert(SearchQuery(query = query))
                        }
                    }
                },
                onViewPlaylist = onPlaylistUrl
            )
        }

        host {
            val (tabIndex, onTabChanged) = rememberPreference(
                homeScreenTabIndexKey,
                defaultValue = 0
            )

            Scaffold(
                topIconButtonId = R.drawable.equalizer,
                onTopIconButtonClick = { settingsRoute() },
                tabIndex = tabIndex,
                onTabChanged = onTabChanged,
                tabColumnContent = { Item ->
                    Item(0, "Quick picks", R.drawable.sparkles)
                    Item(1, "Songs", R.drawable.musical_notes)
                    Item(2, "Playlists", R.drawable.playlist)
                    Item(3, "Artists", R.drawable.person)
                    Item(4, "Albums", R.drawable.disc)
                }
            ) { currentTabIndex ->
                saveableStateHolder.SaveableStateProvider(key = currentTabIndex) {
                    when (currentTabIndex) {
                        0 -> QuickPicks(
                            onAlbumClick = { albumRoute(it) },
                            onArtistClick = { artistRoute(it) },
                            onPlaylistClick = { playlistRoute(it) },
                            onSearchClick = { searchRoute("") }
                        )

                        1 -> HomeSongs(
                            onSearchClick = { searchRoute("") }
                        )

                        2 -> HomePlaylists(
                            onBuiltInPlaylist = { builtInPlaylistRoute(it) },
                            onPlaylistClick = { localPlaylistRoute(it.id) },
                            onSearchClick = { searchRoute("") }
                        )

                        3 -> HomeArtistList(
                            onArtistClick = { artistRoute(it.id) },
                            onSearchClick = { searchRoute("") }
                        )

                        4 -> HomeAlbums(
                            onAlbumClick = { albumRoute(it.id) },
                            onSearchClick = { searchRoute("") }
                        )
                    }
                }
            }
        }
    }
}
