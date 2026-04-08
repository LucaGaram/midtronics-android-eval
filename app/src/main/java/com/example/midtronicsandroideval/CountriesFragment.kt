package com.example.midtronicsandroideval

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.midtronicsandroideval.viewmodel.CountryViewModel

class CountriesFragment : Fragment() {
    var countryDetailFragment: CountryDetailFragment? = null
    val countryViewModel: CountryViewModel by activityViewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        countryDetailFragment = CountryDetailFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_countries, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val countriesRecyclerView = view.findViewById<RecyclerView>(R.id.countries_recycler_view)
        val countries = resources.getStringArray(R.array.countries_array).toList()
        countriesRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        countriesRecyclerView.adapter = CountryListItemAdapter(countries, ::openCountryDetail)

        val divider = DividerItemDecoration(
            countriesRecyclerView.context,
            LinearLayoutManager.VERTICAL
        )
        countriesRecyclerView.addItemDecoration(divider)
    }

    fun openCountryDetail(countryName: String) {
        countryViewModel.loadCountry(countryName)
        countryDetailFragment?.let {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container_view, countryDetailFragment!!)
                .addToBackStack("")
                .commit()
        }
    }

}