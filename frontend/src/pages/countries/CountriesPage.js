import AppComponent from "../../../lib/AppComponent.js";
import "../../components/indicator/IndicatorCountries.js";
import externalization from '../../services/externalization.js';

class CountriesPage extends AppComponent {
  template() {
    return /*html*/ `
            <h2>${externalization("indicator.page-title")}</h2>
            <indicator-countries></indicator-countries>
        `;
  }
}

customElements.define("countries-page", CountriesPage);
