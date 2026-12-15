# SS Business

A React application built with Vite for back office management system.

## Features

- **Login Page**: Simple login interface with direct access to dashboard
- **Dashboard**: Comprehensive back office dashboard with:
  - Accounts overview
  - Recent transactions
  - Quick action buttons
  - System status monitoring
- **Navigation Menu**: Sidebar with all major business functions
- **Responsive Design**: Works on desktop and mobile devices
- **Modern UI**: Clean, professional interface with smooth animations
- **Tailwind CSS**: Utility-first CSS framework for rapid development

## Getting Started

### Prerequisites

- Node.js (version 16 or higher)
- npm or yarn

### Installation

1. Install dependencies:
```bash
npm install
```

2. Start the development server:
```bash
npm run dev
```

3. Open your browser and navigate to `http://localhost:5173`

### Usage

1. **Login**: Click the "Login to Dashboard" button on the login page
2. **Dashboard**: View company accounts, transactions, and system status
3. **Navigation**: Use the sidebar menu to access different business functions
4. **Logout**: Click the "Logout" button in the top-right corner to return to login

### Available Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run preview` - Preview production build
- `npm run lint` - Run ESLint

## Project Structure

```
ssbusiness/
├── public/              # Static assets
├── src/                 # Source code
│   ├── components/      # React components
│   │   ├── Login.jsx    # Login page component (Tailwind CSS)
│   │   ├── Dashboard.jsx # Dashboard component (Tailwind + Custom CSS)
│   │   └── Dashboard.css # Sidebar styles only
│   ├── App.jsx          # Main App component with routing
│   ├── App.css          # App component styles
│   ├── main.jsx         # Application entry point
│   └── index.css        # Global styles with Tailwind directives
├── index.html           # HTML template
├── package.json         # Dependencies and scripts
├── vite.config.js       # Vite configuration
├── tailwind.config.js   # Tailwind CSS configuration
├── postcss.config.js    # PostCSS configuration
├── .eslintrc.cjs        # ESLint configuration
└── .gitignore           # Git ignore file
```

## Technologies Used

- React 18
- React Router DOM
- Vite
- Tailwind CSS
- JavaScript (JSX)
- ESLint

## Styling

This project uses **Tailwind CSS** for rapid UI development:

- **Utility-first approach**: Rapidly build custom designs
- **Custom color palette**: Primary and secondary color schemes
- **Responsive design**: Mobile-first responsive utilities
- **Custom components**: Mix of Tailwind utilities and custom CSS

### Tailwind Configuration

- Custom color palette matching the brand
- Extended font family configuration
- Content paths configured for all React components

## Routes

- `/` - Login page (default)
- `/dashboard` - Main dashboard
- `/*` - Redirects to login page

## Menu Items

The dashboard includes a comprehensive sidebar menu with:
- 📊 Dashboard
- 💰 Expense
- 📝 General Entry
- 🧾 Invoice
- 💳 Payment
- 🛒 Purchase
- 💵 Received Money
- 👥 Users
