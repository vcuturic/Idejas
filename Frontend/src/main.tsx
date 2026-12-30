import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.tsx'
import { PrimeReactProvider } from '@primereact/ui/config';
import { appPreset } from './theme/preset';

const primereact = {
    theme: {
        preset: appPreset,
        options: {
            darkModeSelector: '.app-dark'
        }
    },
    license: import.meta.env.VITE_PRIMEUI_LICENSE
};
 
createRoot(document.getElementById('root')!).render(
    <StrictMode>
        <PrimeReactProvider {...primereact}>
            <App />
        </PrimeReactProvider>
    </StrictMode>
);