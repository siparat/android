package ru.siparat.android.task7

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import org.json.JSONObject
import ru.siparat.android.R
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

class Task7DetailActivity : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar
    private lateinit var contentLayout: ScrollView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task7_detail)

        progressBar = findViewById(R.id.progressBar)
        contentLayout = findViewById(R.id.contentLayout)

        val movie = intent.getSerializableExtra("MOVIE") as? Movie

        if (movie != null && movie.alias.isNotEmpty()) {
            loadMovieDetail(movie.alias)
        } else {
            Toast.makeText(this, "Ошибка: Некорректные данные фильма", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun loadMovieDetail(alias: String) {
        showLoading()
        Thread {
            try {
                val jsonStr = fetchMovieDetail(alias)
                val detail = parseJson(jsonStr)
                
                runOnUiThread {
                    showData(detail)
                }
            } catch (e: Exception) {
                e.printStackTrace()
                runOnUiThread {
                    Toast.makeText(this@Task7DetailActivity, "Ошибка загрузки: ${e.message}", Toast.LENGTH_LONG).show()
                    finish()
                }
            }
        }.start()
    }

    private fun fetchMovieDetail(alias: String): String {
        val url = URL("https://kinmov.xyz/api/movies/get/$alias")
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
        return sb.toString()
    }

    private fun parseJson(json: String): MovieDetail {
        val obj = JSONObject(json)
        
        var posterUrl = obj.optString("poster", "")
        if (posterUrl.startsWith("/")) {
            posterUrl = "https://kinmov.xyz$posterUrl"
        }

        val nameOriginal = obj.optString("nameOriginal", "")
        val nameRussian = obj.optString("nameRussian", "")
        val title = if (nameRussian.isNotEmpty()) nameRussian else nameOriginal
        
        val premiere = obj.optString("premiere", "")

        return MovieDetail(
            title = title,
            year = if (premiere.length >= 4) premiere.substring(0, 4) else "",
            premiere = premiere,
            poster = posterUrl,
            description = obj.optString("description", "Описание отсутствует"),
            ratingKp = obj.optString("ratingKp", "-"),
            ratingImdb = obj.optString("ratingImdb", "-"),
            runtime = obj.optInt("timeMinutes", 0)
        )
    }

    private fun showLoading() {
        progressBar.visibility = View.VISIBLE
        contentLayout.visibility = View.GONE
    }

    private fun showData(detail: MovieDetail) {
        progressBar.visibility = View.GONE
        contentLayout.visibility = View.VISIBLE

        findViewById<TextView>(R.id.detailTitle).text = detail.title
        
        val formattedDate = if (detail.premiere.length >= 10) detail.premiere.substring(0, 10) else detail.premiere
        findViewById<TextView>(R.id.detailYear).text = "Премьера: $formattedDate"
        
        val movie = intent.getSerializableExtra("MOVIE") as? Movie
        findViewById<TextView>(R.id.detailGenre).text = "Жанры: ${movie?.genre?.joinToString(", ") ?: "-"}"

        findViewById<TextView>(R.id.detailRating).text = 
            "KP: ${detail.ratingKp} | IMDB: ${detail.ratingImdb} | Время: ${detail.runtime} мин."
            
        findViewById<TextView>(R.id.detailPlot).text = detail.description

        val posterView = findViewById<ImageView>(R.id.detailPoster)
        Glide.with(this)
            .load(detail.poster)
            .into(posterView)
    }

    data class MovieDetail(
        val title: String,
        val year: String,
        val premiere: String,
        val poster: String,
        val description: String,
        val ratingKp: String,
        val ratingImdb: String,
        val runtime: Int
    )
}
