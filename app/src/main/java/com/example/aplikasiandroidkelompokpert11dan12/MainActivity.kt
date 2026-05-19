package com.example.aplikasiandroidkelompokpert11dan12

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aplikasiandroidkelompokpert11dan12.adapter.InternshipAdapter
import com.example.aplikasiandroidkelompokpert11dan12.database.InternshipDbHelper

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: InternshipAdapter
    private lateinit var dbHelper: InternshipDbHelper
    private var currentMode = InternshipAdapter.MODE_LIST

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        dbHelper = InternshipDbHelper(this)
        recyclerView = findViewById(R.id.recyclerView)

        setupRecyclerView()
        loadData()
    }

    private fun setupRecyclerView() {
        adapter = InternshipAdapter(
            emptyList(),
            currentMode,
            onItemClick = { internship ->
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("EXTRA_INTERNSHIP", internship)
                startActivity(intent)
            },
            onApplyClick = { internship ->
                Toast.makeText(this, "Berhasil melamar ke ${internship.companyName}!", Toast.LENGTH_LONG).show()
            }
        )
        recyclerView.adapter = adapter
        updateLayoutManager()
    }

    private fun updateLayoutManager() {
        recyclerView.layoutManager = when (currentMode) {
            InternshipAdapter.MODE_GRID -> GridLayoutManager(this, 2)
            else -> LinearLayoutManager(this)
        }
        adapter.updateViewMode(currentMode)
    }

    private fun loadData() {
        val data = dbHelper.getAllInternships()
        adapter.updateData(data)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_list -> {
                currentMode = InternshipAdapter.MODE_LIST
                updateLayoutManager()
                Toast.makeText(this, "Tampilan: List View", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_grid -> {
                currentMode = InternshipAdapter.MODE_GRID
                updateLayoutManager()
                Toast.makeText(this, "Tampilan: Grid View", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_card -> {
                currentMode = InternshipAdapter.MODE_CARD
                updateLayoutManager()
                Toast.makeText(this, "Tampilan: Card View", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
