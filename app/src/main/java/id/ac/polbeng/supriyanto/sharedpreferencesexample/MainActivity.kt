// MainActivity.kt
package id.ac.polbeng.supriyanto.sharedpreferencesexample

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import id.ac.polbeng.supriyanto.sharedpreferencesexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    companion object {
        // konstanta RPL yang kamu maksud
        const val RPL = "RPL"
    }

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // gunakan filename yang konsisten: "$packageName-RPL"
        val filename = "$packageName-$RPL"
        val pref = getSharedPreferences(filename, Context.MODE_PRIVATE)

        // --- BUTTON SAVE ---
        binding.btnSave.setOnClickListener {
            val editor = pref.edit()
            editor.putString("FirstName", binding.etFirstName.text.toString())
            editor.putString("LastName", binding.etLastName.text.toString())
            editor.apply()
            Toast.makeText(this, "Saved Data!", Toast.LENGTH_LONG).show()
        }

        // --- BUTTON LOAD (dari activity ini) ---
        binding.btnLoad.setOnClickListener {
            val firstName = pref.getString("FirstName", "")
            val lastName = pref.getString("LastName", "")
            binding.etFirstName.setText(firstName)
            binding.etLastName.setText(lastName)
            binding.tvOutput.text = "$firstName $lastName"
        }

        // --- OPEN SECOND ACTIVITY ---
        binding.btnSecondActivity.setOnClickListener {
            val intent = Intent(this@MainActivity, SecondActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        binding.etFirstName.setText("")
        binding.etLastName.setText("")
        binding.tvOutput.text = ""
    }
}
