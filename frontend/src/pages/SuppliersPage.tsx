export default function SuppliersPage() {
  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-50 via-blue-50 to-indigo-50 py-8">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="text-center mb-12">
          <h1 className="text-4xl font-bold text-slate-800 mb-4">Suppliers</h1>
          <p className="text-lg text-slate-600">
            Connect with verified suppliers and build lasting business
            relationships.
          </p>
        </div>

        <div className="bg-white/80 backdrop-blur-sm p-8 rounded-2xl border border-slate-200/60 text-center">
          <div className="text-6xl mb-4">🤝</div>
          <h2 className="text-2xl font-semibold text-slate-800 mb-4">
            Coming Soon
          </h2>
          <p className="text-slate-600 mb-6">
            We're creating a comprehensive supplier directory. Stay tuned!
          </p>
          <div className="flex justify-center space-x-4">
            <div className="w-3 h-3 bg-blue-500 rounded-full animate-bounce"></div>
            <div
              className="w-3 h-3 bg-blue-500 rounded-full animate-bounce"
              style={{ animationDelay: "0.1s" }}
            ></div>
            <div
              className="w-3 h-3 bg-blue-500 rounded-full animate-bounce"
              style={{ animationDelay: "0.2s" }}
            ></div>
          </div>
        </div>
      </div>
    </div>
  );
}
