import env from "../../config.env.json" with { type: "json" };
const API_URL = env.API_URL;

export default async function getAllCountries() {
  try {
    const response = await fetch(API_URL + '/countries', {
      method: "GET",
      headers: {
        "Content-Type": "application/json",
      },
    });
    if (!response.ok) {
      throw new Error(`Response status: ${response.status}`);
    }
    const result = await response.json();
    return result;
  } catch (error) {
    console.error(error.message);
  }
}
