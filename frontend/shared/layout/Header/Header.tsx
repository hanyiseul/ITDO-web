import Logo from "@/shared/components/Logo/Logo"
import "./Header.css"
import { menuList } from "@/shared/constants/siteNavigation"
import Link from "next/link"

const Header = () => {
  return (
    <header className="header">
      <Logo />
      <ul className="menuList">
        {menuList.map(menu => {
          const isContact = menu.path === "/contact";
          return (
            <li key={menu.path}>
              <Link href={menu.path} className={isContact ? "menuBtn" : "menuLink"}
              >
                {menu.label}
              </Link>
            </li>
          )
        })}
      </ul>
    </header>
  )
}
export default Header