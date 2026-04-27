import { FormProvider } from './contexts/FormContext';
import MultiStepForm from './components/MultiStepForm';
import { useAuth } from '../auth/AuthContext';

export default function ClientContractForm() {

    const { user } = useAuth();

    const initialFormData = {
        insuredPersons: [{
            firstName: user?.firstName || '',
            lastName: user?.lastName || '',
            email: user?.email || '',
            address: user?.address || '',
            phoneNumber: user?.phoneNumber || '',
            isMainInsured: true,
            yearsOfDriving: ''
        }],
        contractType: '',
        startDate: '',
        endDate: '',
        vehicleBrand: '',
        vehicleModel: '',
        vehicleYear: '',
        drivenDistanceByYear: '',
        flightClass: '',
        coverageType: '',
        deductible: '',
        carbonOffsetting: false,
        options: [],
        airportDeparture: null,
        airportArrival: null,
        signature: null,
    };

    return (
        <FormProvider initialFormData={initialFormData}>
            <MultiStepForm />
        </FormProvider>
    );
}