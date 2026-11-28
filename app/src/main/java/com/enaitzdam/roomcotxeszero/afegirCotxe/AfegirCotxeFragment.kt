package com.enaitzdam.roomcotxeszero.afegirCotxe

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.enaitzdam.roomcotxeszero.R
import com.enaitzdam.roomcotxeszero.databinding.FragmentAfegirCotxeBinding

class AfegirCotxeFragment : Fragment() {
    private lateinit var binding: FragmentAfegirCotxeBinding
    private lateinit var afegirCotxeViewmodel: afegirCotxeViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_afegir_cotxe, container, false
        )
        afegirCotxeViewmodel = ViewModelProvider(this).get(afegirCotxeViewModel::class.java)

        binding.buttonInsert.setOnClickListener {
            val marca = binding.editTextMarca.text.toString()
            val any = binding.editTextAny.text.toString().toIntOrNull()
            val combustible = binding.editTextCombustible.text.toString()
            val cavalls = binding.editTextCavalls.text.toString().toIntOrNull()
            val esTractor = binding.checkBoxTractor.isChecked

            if (any != null && cavalls != null && marca.isNotBlank()) {
                if (esTractor) {
                    afegirCotxeViewmodel.nouTractor(requireContext(), any, combustible, marca, cavalls)
                    Toast.makeText(requireContext(), "Tractor inserit", Toast.LENGTH_SHORT).show()
                } else {
                    afegirCotxeViewmodel.nouCotxe(requireContext(), any, combustible, marca, cavalls)
                    Toast.makeText(requireContext(), "Cotxe inserit", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(requireContext(), "Omple tots els camps correctament", Toast.LENGTH_SHORT).show()
            }
        }

        binding.buttonGoToLlistar.setOnClickListener {
            findNavController().navigate(R.id.action_afegirCotxeFragment_to_llistatCotxesFragment)
        }
        return binding.root
    }
}