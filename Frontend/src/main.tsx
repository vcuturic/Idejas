import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.tsx'
import { PrimeReactProvider } from '@primereact/ui/config';
import Aura from '@primeuix/themes/aura';

const primereact = {
    theme: {
        preset: Aura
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