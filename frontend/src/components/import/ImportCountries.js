import AppComponent from "../../../lib/AppComponent.js";
import getAllCountries from "../../services/api.js";
import externalization from "../../services/externalization.js";

class ImportCountries extends AppComponent {
  beforeRender() {}

  template() {
    return /*html*/ `
      <button id="country-import" type="button" class="btn btn-primary btn-lg">
        ${externalization("import.button")}
      </button>
      <div id="countries-list" class="row row-cols-1 row-cols-md-3 g-3 mt-3"></div>
    `;
  }

  afterRender() {
    const countryImportButton = this.querySelector("#country-import");
    const countriesList = this.querySelector("#countries-list");

    countryImportButton.addEventListener("click", async () => {
      const countries = await getAllCountries();
      if (!countries) return;

      countriesList.innerHTML = countries
        .map(
          (country) => /*html*/ `
            <div class="col">
              <div class="card h-100">
                <img
                  src="${country.flagUrl}"
                  class="card-img-top"
                  alt="${country.commonName}"
                  style="height: 160px; object-fit: cover;"
                >
                <div class="card-body d-flex flex-column justify-content-center align-items-center text-center gap-2">
                  <h5 class="card-title mb-0">${country.commonName}</h5>
                  <a
                    href="/frontend/src/pages/countries/index.html?id=${country.id}"
                    class="btn btn-sm btn-outline-primary"
                  >
                    📊 Indicators
                  </a>
                </div>
              </div>
            </div>
          `,
        )
        .join("");
    });
  }
}

customElements.define("import-countries", ImportCountries);