package ru.siparat.android.task7

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray
import ru.siparat.android.R
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

class Task7Activity : AppCompatActivity() {

    private lateinit var adapter: MovieAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var errorLayout: LinearLayout
    private lateinit var errorText: TextView
    private lateinit var retryButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task7)

        recyclerView = findViewById(R.id.moviesRecyclerView)
        progressBar = findViewById(R.id.progressBar)
        errorLayout = findViewById(R.id.errorLayout)
        errorText = findViewById(R.id.errorText)
        retryButton = findViewById(R.id.retryButton)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = MovieAdapter(emptyList()) { movie ->
            val intent = Intent(this, Task7DetailActivity::class.java)
            intent.putExtra("MOVIE", movie)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        retryButton.setOnClickListener {
            loadMovies()
        }

        loadMovies()
    }

    private fun loadMovies() {
        showLoading()
        Thread {
            try {
                val genreMap = fetchGenres()
                val moviesJson = fetchMovies("шрэк")
                val movies = parseJson(moviesJson, genreMap)
                
                runOnUiThread {
                    showData(movies)
                }
            } catch (e: Exception) {
                e.printStackTrace()
                runOnUiThread {
                    showError("Ошибка: ${e.message}")
                }
            }
        }.start()
    }

    private fun fetchGenres(): Map<Int, String> {
        val url = URL("https://kinmov.xyz/api/movies/genres")
        val connection = url.openConnection() as HttpURLConnection
        connection.requestMethod = "GET"
        connection.connectTimeout = 5000
        connection.readTimeout = 5000

        val reader = BufferedReader(InputStreamReader(connection.inputStream))
        val sb = StringBuilder()
        var line: String?
        while (reader.readLine().also { line = it } != null) {
            sb.append(line)
        }
        reader.close()

        val map = mutableMapOf<Int, String>()
        val jsonArray = JSONArray(sb.toString())
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            map[obj.getInt("id")] = obj.getString("name")
        }
        return map
    }

    private fun fetchMovies(query: String): String {
        val url = URL("https://kinmov.xyz/api/movies/search/byQuery")
        val connection = url.openConnection() as HttpURLConnection
        connection.requestMethod = "POST"
        connection.doOutput = true
        connection.setRequestProperty("Content-Type", "application/json")
        connection.connectTimeout = 5000
        connection.readTimeout = 5000

        val jsonBody = "{\"q\": \"$query\", \"sort\": 0}"
        connection.outputStream.use { it.write(jsonBody.toByteArray()) }

        val reader = BufferedReader(InputStreamReader(connection.inputStream))
        val sb = StringBuilder()
        var line: String?
        while (reader.readLine().also { line = it } != null) {
            sb.append(line)
        }
        reader.close()
        return sb.toString()
    }

    private fun parseJson(json: String, genreMap: Map<Int, String>): List<Movie> {
        val movies = mutableListOf<Movie>()
        val jsonArray = JSONArray(json)
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            
            val genreList = mutableListOf<String>()
            val genreIds = obj.optJSONArray("genres")
            if (genreIds != null) {
                for (j in 0 until genreIds.length()) {
                    val id = genreIds.optInt(j)
                    genreMap[id]?.let { genreList.add(it) }
                }
            }

            val premiere = obj.optString("premiere", "")
            val year = if (premiere.length >= 4) premiere.substring(0, 4).toIntOrNull() ?: 0 else 0
            val nameOriginal = obj.optString("nameOriginal", "")
            val nameRussian = obj.optString("nameRussian", "")

            val title = if (nameRussian.isNotEmpty()) nameRussian else nameOriginal

            var posterUrl = obj.optString("poster", "")
            if (posterUrl.startsWith("/")) {
                posterUrl = "https://kinmov.xyz$posterUrl"
            }

            val movie = Movie(
                id = obj.optInt("id"),
                title = title,
                nameOriginal = nameOriginal,
                nameRussian = nameRussian,
                year = year,
                premiere = premiere,
                genre = genreList,
                poster = posterUrl,
                secondPoster = obj.optString("secondPoster", ""),
                alias = obj.optString("alias", ""),
                runtime = obj.optInt("timeMinutes", 0)
            )
            movies.add(movie)
        }
        return movies
    }

    private fun showLoading() {
        progressBar.visibility = View.VISIBLE
        recyclerView.visibility = View.GONE
        errorLayout.visibility = View.GONE
    }

    private fun showData(movies: List<Movie>) {
        progressBar.visibility = View.GONE
        recyclerView.visibility = View.VISIBLE
        errorLayout.visibility = View.GONE
        adapter.updateList(movies)
    }

    private fun showError(message: String) {
        progressBar.visibility = View.GONE
        recyclerView.visibility = View.GONE
        errorLayout.visibility = View.VISIBLE
        errorText.text = message
    }
}