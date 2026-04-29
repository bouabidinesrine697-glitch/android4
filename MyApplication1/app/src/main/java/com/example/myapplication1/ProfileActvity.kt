package com.example.myapplication1

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication1.TokenManager  // ✅ No 'api' subfolder
import com.example.myapplication1.databinding.ActivityProfilBinding
import kotlinx.coroutines.launch

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfilBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        binding = ActivityProfilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadProfile()
        loadMedicationCount()
        setupClickListeners()
    }

    private fun loadProfile() {
        binding.tvProfileName.text =
            "${TokenManager.getFirstName(this)} ${TokenManager.getLastName(this)}"
        binding.tvProfileEmail.text = TokenManager.getEmail(this) ?: "-"
    }

    private fun loadMedicationCount() {
        lifecycleScope.launch {

        }
    }

    private fun setupClickListeners() {
        binding.btnBack.setOnClickListener { finish() }
        binding.btnLogout.setOnClickListener { showLogoutDialog() }
    }

    private fun showLogoutDialog() {
        AlertDialog.Builder(this)
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Logout") { _, _ ->
                TokenManager.logout(this)  // ✅ Use logout() directly
                startActivity(
                    Intent(this, LoginActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                                Intent.FLAG_ACTIVITY_CLEAR_TASK
                    }
                )
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}