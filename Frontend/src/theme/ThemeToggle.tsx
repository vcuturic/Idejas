import { useState } from 'react'
import { Moon, Sun } from '@primeicons/react'
import { Button } from '@primereact/ui/button'

// The script in index.html sets the initial theme before the first paint.
// Keep the class name and storage key the same in both places.
const DARK_CLASS = 'app-dark'
const STORAGE_KEY = 'theme'

export default function ThemeToggle() {
    const [isDark, setIsDark] = useState(
        () => document.documentElement.classList.contains(DARK_CLASS)
    )

    function toggleTheme() {
        const nextIsDark = !isDark
        const theme = nextIsDark ? 'dark' : 'light'

        document.documentElement.classList.toggle(DARK_CLASS, nextIsDark)
        document.documentElement.style.colorScheme = theme
        setIsDark(nextIsDark)

        try {
            localStorage.setItem(STORAGE_KEY, theme)
        } catch {
            // Storage can be blocked; the theme still applies until the page reloads.
        }
    }

    const label = isDark ? 'Switch to light theme' : 'Switch to dark theme'

    return (
        <Button
            type="button"
            variant="text"
            severity="secondary"
            rounded
            iconOnly
            aria-label={label}
            title={label}
            onClick={toggleTheme}
        >
            {isDark ? <Sun /> : <Moon />}
        </Button>
    )
}
