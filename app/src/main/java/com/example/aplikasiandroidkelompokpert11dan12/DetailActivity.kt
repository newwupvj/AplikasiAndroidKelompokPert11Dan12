package com.example.aplikasiandroidkelompokpert11dan12

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.aplikasiandroidkelompokpert11dan12.model.Internship

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val internship = intent.getSerializableExtra("EXTRA_INTERNSHIP") as? Internship

        if (internship != null) {
            findViewById<ImageView>(R.id.ivDetailLogo).setImageResource(internship.imageResId)
            findViewById<TextView>(R.id.tvDetailPosition).text = internship.position
            findViewById<TextView>(R.id.tvDetailCompany).text = internship.companyName
            findViewById<TextView>(R.id.tvDetailLocation).text = internship.location
            findViewById<TextView>(R.id.tvDetailDescription).text = internship.description

            findViewById<Button>(R.id.btnApplyDetail).setOnClickListener {
                Toast.makeText(this, "Lamaran Anda ke ${internship.companyName} sedang diproses!", Toast.LENGTH_LONG).show()
                finish()
            }
        }
    }
}
