import { useState, useEffect } from "react";
import { motion } from "framer-motion";

export default function Portfolio() {
  const [darkMode, setDarkMode] = useState(true);

  useEffect(() => {
    document.documentElement.classList.toggle("dark", darkMode);
  }, [darkMode]);

  return (
    <div className={darkMode ? "bg-gray-900 text-white" : "bg-white text-gray-900"}>
      {/* Navbar */}
      <nav className="fixed w-full top-0 z-50 backdrop-blur bg-opacity-70 flex justify-between items-center p-4 shadow-md">
        <h1 className="font-bold text-lg">ANTHONY WANJOHI WA MITURA</h1>
        <div className="space-x-4 hidden md:block">
          <a href="#home">Home</a>
          <a href="#about">About</a>
          <a href="#services">Services</a>
          <a href="#contact">Contact</a>
        </div>
        <button
          onClick={() => setDarkMode(!darkMode)}
          className="px-3 py-1 rounded bg-blue-500 text-white"
        >
          Mode
        </button>
      </nav>

      {/* Home */}
      <section id="home" className="h-screen flex flex-col justify-center items-center text-center">
        <motion.h2
          initial={{ opacity: 0, y: -50 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 1 }}
          className="text-5xl font-bold mb-4"
        >
          Welcome to My Portfolio
        </motion.h2>
        <motion.p initial={{ opacity: 0 }} animate={{ opacity: 1 }} transition={{ delay: 1 }}>
          Showcasing my work, services, and passion.
        </motion.p>
      </section>

      {/* About */}
      <section id="about" className="p-10">
        <motion.h2 whileInView={{ opacity: 1 }} initial={{ opacity: 0 }} className="text-3xl font-semibold mb-4">
          About
        </motion.h2>
        <p>I am Anthony Wanjohi Wa Mitura, focused on delivering innovative solutions.</p>
      </section>

      {/* Services */}
      <section id="services" className="p-10">
        <motion.h2 whileInView={{ opacity: 1 }} initial={{ opacity: 0 }} className="text-3xl font-semibold mb-4">
          Services
        </motion.h2>
        <div className="grid md:grid-cols-3 gap-6">
          {["Web Development", "UI/UX Design", "Consulting"].map((service, i) => (
            <motion.div key={i} whileHover={{ scale: 1.05 }} className="p-6 rounded-2xl shadow-lg">
              {service}
            </motion.div>
          ))}
        </div>
      </section>

      {/* Gallery with real Mitura images */}
      <section className="p-10">
        <h2 className="text-3xl font-semibold mb-4">Mitura Gallery</h2>
  );
}