package com.example.a20fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.a20fragments.databinding.FragmentDiceBinding

class DiceFragment : Fragment(R.layout.fragment_dice) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentDiceBinding.bind(view)

        binding.btnRoll.setOnClickListener {
            // Бросок кубика: случайное число от 1 до 6
            val result = (1..6).random()
            binding.tvResult.text = result.toString()
        }
    }
}