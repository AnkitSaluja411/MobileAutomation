package com.abnamro.apps.referenceandroid

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import com.abnamro.apps.referenceandroid.databinding.ActivityMainBinding  // ✅ NEW: View Binding import
import android.view.Menu
import android.view.MenuItem

// import kotlinx.android.synthetic.main.activity_main.*   // ❌ OLD: synthetic binding (deprecated)

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding   // ✅ NEW: declare binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ❌ OLD:
        // setContentView(R.layout.activity_main)

        // ✅ NEW: inflate binding and set root view
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ❌ OLD:
        // setSupportActionBar(toolbar)

        // ✅ NEW: use binding reference
        setSupportActionBar(binding.toolbar)

        // ❌ OLD:
        // fab.setOnClickListener { view ->

        // ✅ NEW: use binding reference
        binding.fab.setOnClickListener { view ->
            Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                .setAction("Action", null).show()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        return when (item.itemId) {
            R.id.action_settings -> true
            else -> super.onOptionsItemSelected(item)
        }
    }
}
