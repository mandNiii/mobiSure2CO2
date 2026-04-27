import CarbonService from "../service/carbonService";

export const delegateVehicleSpecificCo2Calculation = async (subscriptionRequest) => {

    const transportationType = subscriptionRequest.transportationType;

    try {
        switch (transportationType) {
            case 'Voiture': {
                const carRequest = buildCarRequestFromSubscriptionRequest(subscriptionRequest);
                return await CarbonService.estimateByVehicleModel(carRequest);
            }
            case 'Avion': {
                const planeRequest = buildPlaneRequestFromSubscriptionRequest(subscriptionRequest);
                return await CarbonService.estimateFlightTravel(planeRequest);
            }
            default:
                console.warn(`Unknown transportation type: ${transportationType}`);
                return undefined;
        }
    } catch (error) {
        console.error('Error calculating CO2:', error);
        throw new Error('Failed to calculate CO2 emissions');
    }
};

const buildCarRequestFromSubscriptionRequest = (subscriptionRequest) => {
    return {
        vehicleMake: subscriptionRequest.vehicleBrand,
        vehicleModel: subscriptionRequest.vehicleModel,
        distanceValue: subscriptionRequest.drivenDistanceByYear || 10000,
        distanceUnit: "km"
    };
}

const buildPlaneRequestFromSubscriptionRequest = (subscriptionRequest) => {
    return {
        iataFrom: subscriptionRequest.airportDeparture,
        iataTo: subscriptionRequest.airportArrival,
        flightClass: subscriptionRequest.flightClass,
        passengers: subscriptionRequest.insuredPersons ? subscriptionRequest.insuredPersons.length : 1
    };
}