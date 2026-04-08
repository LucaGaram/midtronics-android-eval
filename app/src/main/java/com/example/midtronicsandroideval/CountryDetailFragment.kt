package com.example.midtronicsandroideval

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.midtronicsandroideval.domain.CountryDetailState
import com.example.midtronicsandroideval.viewmodel.CountryViewModel
import kotlinx.coroutines.launch


class CountryDetailFragment : Fragment() {

    val countryViewModel: CountryViewModel by activityViewModels()

    var nameView: TextView? = null
    var capitalView: TextView? = null
    var populationView: TextView? = null
    var areaView: TextView? = null
    var regionView: TextView? = null
    var subregionView: TextView? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_country_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        nameView = view.findViewById(R.id.country_detail_name)
        capitalView = view.findViewById(R.id.country_detail_capital)
        populationView = view.findViewById(R.id.country_detail_population)
        areaView = view.findViewById(R.id.country_detail_area)
        regionView = view.findViewById(R.id.country_detail_region)
        subregionView = view.findViewById(R.id.country_detail_subregion)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                countryViewModel.countryDetailState.collect { countryDetailState ->
                    render(countryDetailState)
                }
            }
        }

    }

    private fun render(countryDetailState: CountryDetailState) {
        val countryDetail = (countryDetailState as? CountryDetailState.Success)?.data

        nameView?.text = when (countryDetailState) {
            is CountryDetailState.Success -> {
                countryDetailState.data.name
            }

            is CountryDetailState.Error -> {
                "Something went wrong..."
            }

            is CountryDetailState.LOADING -> {
                "Loading.."
            }

            else -> {
                "Uninitialized"
            }
        }


        capitalView?.text = countryDetail?.capital ?: "-"
        populationView?.text = countryDetail?.population ?: "-"
        areaView?.text = countryDetail?.area ?: "-"
        regionView?.text = countryDetail?.region ?: "-"
        subregionView?.text = countryDetail?.subregion ?: "-"


    }
}