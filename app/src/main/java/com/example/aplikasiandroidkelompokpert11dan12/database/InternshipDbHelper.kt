package com.example.aplikasiandroidkelompokpert11dan12.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.aplikasiandroidkelompokpert11dan12.model.Internship

class InternshipDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "Simag.db"
        private const val DATABASE_VERSION = 1

        const val TABLE_INTERNSHIPS = "internships"
        const val COLUMN_ID = "id"
        const val COLUMN_COMPANY = "company_name"
        const val COLUMN_POSITION = "position"
        const val COLUMN_LOCATION = "location"
        const val COLUMN_DESCRIPTION = "description"
        const val COLUMN_IMAGE = "image_res_id"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = ("CREATE TABLE $TABLE_INTERNSHIPS (" +
                "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "$COLUMN_COMPANY TEXT," +
                "$COLUMN_POSITION TEXT," +
                "$COLUMN_LOCATION TEXT," +
                "$COLUMN_DESCRIPTION TEXT," +
                "$COLUMN_IMAGE INTEGER)")
        db.execSQL(createTable)
        seedData(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_INTERNSHIPS")
        onCreate(db)
    }

    private fun seedData(db: SQLiteDatabase) {
        val internships = listOf(
            Internship(0, "Google", "Android Developer Intern", "Jakarta, Indonesia", "Work on cutting edge Android features.", android.R.drawable.ic_menu_gallery),
            Internship(0, "Shopee", "UI/UX Design Intern", "Singapore", "Help design the next generation of e-commerce.", android.R.drawable.ic_menu_camera),
            Internship(0, "Gojek", "Backend Engineering Intern", "Bangalore, India", "Scale services for millions of users.", android.R.drawable.ic_menu_slideshow),
            Internship(0, "Tokopedia", "Product Management Intern", "Jakarta, Indonesia", "Shape the future of Indonesia's marketplace.", android.R.drawable.ic_menu_agenda),
            Internship(0, "Traveloka", "Data Science Intern", "Tangerang, Indonesia", "Uncover insights from travel data.", android.R.drawable.ic_menu_day),
            Internship(0, "Meta", "Software Engineer Intern", "Menlo Park, CA", "Connect the world through technology.", android.R.drawable.ic_menu_compass),
        )

        for (internship in internships) {
            val values = ContentValues().apply {
                put(COLUMN_COMPANY, internship.companyName)
                put(COLUMN_POSITION, internship.position)
                put(COLUMN_LOCATION, internship.location)
                put(COLUMN_DESCRIPTION, internship.description)
                put(COLUMN_IMAGE, internship.imageResId)
            }
            db.insert(TABLE_INTERNSHIPS, null, values)
        }
    }

    fun getAllInternships(): List<Internship> {
        val list = mutableListOf<Internship>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_INTERNSHIPS", null)

        if (cursor.moveToFirst()) {
            do {
                val internship = Internship(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_COMPANY)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_POSITION)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCATION)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IMAGE))
                )
                list.add(internship)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }
}
