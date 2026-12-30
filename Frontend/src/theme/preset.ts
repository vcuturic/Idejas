import { definePreset } from '@primeuix/themes'
import Aura from '@primeuix/themes/aura'

// Light mode is white with blue and red. In every light-dark() pair, the second value is Aura's
// own dark value, so dark mode stays plain Aura apart from the blue primary colour.
export const appPreset = definePreset(Aura, {
    semantic: {
        primary: {
            50: '{blue.50}',
            100: '{blue.100}',
            200: '{blue.200}',
            300: '{blue.300}',
            400: '{blue.400}',
            500: '{blue.500}',
            600: '{blue.600}',
            700: '{blue.700}',
            800: '{blue.800}',
            900: '{blue.900}',
            950: '{blue.950}',
            color: 'light-dark({primary.600}, {primary.400})',
            hoverColor: 'light-dark({primary.700}, {primary.300})',
            activeColor: 'light-dark({primary.800}, {primary.200})',
        },
        content: {
            borderColor: 'light-dark({blue.200}, {surface.700})',
        },
    },
    components: {
        avatar: {
            root: {
                background: 'light-dark({blue.100}, {content.border.color})',
                color: 'light-dark({blue.800}, {content.color})',
            },
        },
        tag: {
            secondary: {
                background: 'light-dark({blue.50}, {surface.800})',
                color: 'light-dark({blue.700}, {surface.300})',
            },
            info: {
                background: 'light-dark({blue.600}, color-mix(in srgb, {sky.500}, transparent 84%))',
                color: 'light-dark(#ffffff, {sky.300})',
            },
            danger: {
                background: 'light-dark({red.600}, color-mix(in srgb, {red.500}, transparent 84%))',
                color: 'light-dark(#ffffff, {red.300})',
            },
        },
    },
})
