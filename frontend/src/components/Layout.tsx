import { Suspense } from "react";
import { Outlet, Link } from "react-router-dom";
import { ShoppingCart, Search, Bell, Menu } from "lucide-react";
import ScrollToTopButton from "./ScrollToTopButton";

export default function Layout() {
  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-50 via-blue-50 to-indigo-50">
      {/* Navigation Bar */}
      <nav className="bg-white border-b border-slate-200 sticky top-0 z-50">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="flex justify-between h-16">
            <div className="flex items-center">
              <Link to="/" className="flex items-center">
                <div className="w-8 h-8 bg-gradient-to-r from-blue-600 to-purple-600 rounded-lg mr-3 flex items-center justify-center">
                  <svg
                    className="w-5 h-5 text-white"
                    fill="currentColor"
                    viewBox="0 0 20 20"
                  >
                    <path d="M13 6a3 3 0 11-6 0 3 3 0 016 0zM18 8a2 2 0 11-4 0 2 2 0 014 0zM14 15a4 4 0 00-8 0v3h8v-3z" />
                  </svg>
                </div>
                <span className="text-xl font-bold text-slate-800">
                  MarketHub Pro
                </span>
              </Link>
              <div className="hidden md:ml-10 md:flex space-x-8">
                <Link
                  to="/products"
                  className="text-slate-600 hover:text-blue-600 font-medium transition-colors"
                >
                  Products
                </Link>
                <Link
                  to="/suppliers"
                  className="text-slate-600 hover:text-blue-600 font-medium transition-colors"
                >
                  Suppliers
                </Link>
                <Link
                  to="/solutions"
                  className="text-slate-600 hover:text-blue-600 font-medium transition-colors"
                >
                  Solutions
                </Link>
              </div>
            </div>

            <div className="flex items-center space-x-4">
              <div className="hidden md:block relative">
                <input
                  type="text"
                  placeholder="Search products..."
                  className="w-64 px-4 py-2 pl-10 pr-4 text-sm border border-slate-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white"
                />
                <Search className="absolute left-3 top-2.5 h-4 w-4 text-slate-400" />
              </div>

              <button className="p-2 text-slate-600 hover:text-blue-600 transition-colors">
                <Bell className="h-5 w-5" />
              </button>

              <button className="p-2 text-slate-600 hover:text-blue-600 transition-colors">
                <ShoppingCart className="h-5 w-5" />
              </button>

              <div className="flex items-center space-x-3">
                <Link
                  to="/login"
                  className="text-slate-600 hover:text-blue-600 font-medium transition-colors"
                >
                  Sign In
                </Link>
                <Link
                  to="/register"
                  className="bg-gradient-to-r from-blue-600 to-purple-600 text-white px-4 py-2 rounded-lg font-medium hover:from-blue-700 hover:to-purple-700 transition-all duration-200"
                >
                  Get Started
                </Link>
              </div>

              <button className="md:hidden p-2 text-slate-600 hover:text-blue-600 transition-colors">
                <Menu className="h-5 w-5" />
              </button>
            </div>
          </div>
        </div>
      </nav>

      {/* Main Content */}
      <main>
        <Suspense
          fallback={
            <div className="flex items-center justify-center min-h-[400px]">
              <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
            </div>
          }
        >
          <Outlet />
        </Suspense>
      </main>

      {/* Footer */}
      <footer className="bg-slate-900 text-white">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
          <div className="grid grid-cols-1 md:grid-cols-4 gap-8">
            <div>
              <div className="flex items-center mb-4">
                <div className="w-8 h-8 bg-gradient-to-r from-blue-600 to-purple-600 rounded-lg mr-3 flex items-center justify-center">
                  <svg
                    className="w-5 h-5 text-white"
                    fill="currentColor"
                    viewBox="0 0 20 20"
                  >
                    <path d="M13 6a3 3 0 11-6 0 3 3 0 016 0zM18 8a2 2 0 11-4 0 2 2 0 014 0zM14 15a4 4 0 00-8 0v3h8v-3z" />
                  </svg>
                </div>
                <span className="text-xl font-bold">MarketHub Pro</span>
              </div>
              <p className="text-slate-400 text-sm">
                The leading B2B marketplace connecting businesses worldwide with
                verified suppliers and innovative solutions.
              </p>
            </div>

            <div>
              <h3 className="font-semibold mb-4">Platform</h3>
              <div className="space-y-2 text-sm text-slate-400">
                <Link
                  to="/products"
                  className="block hover:text-white transition-colors"
                >
                  Products
                </Link>
                <Link
                  to="/suppliers"
                  className="block hover:text-white transition-colors"
                >
                  Suppliers
                </Link>
                <Link
                  to="/solutions"
                  className="block hover:text-white transition-colors"
                >
                  Solutions
                </Link>
                <Link
                  to="/dashboard"
                  className="block hover:text-white transition-colors"
                >
                  Dashboard
                </Link>
              </div>
            </div>

            <div>
              <h3 className="font-semibold mb-4">Company</h3>
              <div className="space-y-2 text-sm text-slate-400">
                <button className="block hover:text-white transition-colors text-left">
                  About Us
                </button>
                <button className="block hover:text-white transition-colors text-left">
                  Careers
                </button>
                <button className="block hover:text-white transition-colors text-left">
                  Press
                </button>
                <button className="block hover:text-white transition-colors text-left">
                  Contact
                </button>
              </div>
            </div>

            <div>
              <h3 className="font-semibold mb-4">Support</h3>
              <div className="space-y-2 text-sm text-slate-400">
                <button className="block hover:text-white transition-colors text-left">
                  Help Center
                </button>
                <button className="block hover:text-white transition-colors text-left">
                  Documentation
                </button>
                <button className="block hover:text-white transition-colors text-left">
                  API Reference
                </button>
                <button className="block hover:text-white transition-colors text-left">
                  Status
                </button>
              </div>
            </div>
          </div>

          <div className="border-t border-slate-800 mt-8 pt-8 flex justify-between items-center text-sm text-slate-400">
            <p>&copy; 2025 MarketHub Pro. All rights reserved.</p>
            <div className="flex items-center space-x-2">
              <span className="text-green-400">🟢</span>
              <span>All Systems Operational</span>
            </div>
          </div>
        </div>
      </footer>

      {/* Scroll to Top Button */}
      <ScrollToTopButton />
    </div>
  );
}
