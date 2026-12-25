import Logo from "@/shared/components/Logo/Logo"
import { menuList } from "@/shared/constants/siteNavigation";
import Link from "next/link";
import Button from "@/shared/components/Button/Button";
import "./Footer.css"
import LinkButton from "@/shared/components/LinkButton/LinkButton";

const Footer = () => {
  return (
    <footer className="footer">
      <div className="footerBrand">
        <Logo />
        <span className="logo-text">IT DevOps Web Agency</span>
      </div>

      <ul className="menuList">
        {menuList.map(menu => {
          return (
            <li key={menu.path}>
              <Link href={menu.path} className="menuLink"
              >
                {menu.label}
              </Link>
            </li>
          )
        })}
      </ul>

      <div className="info">
        <span>아이티 주식회사 · 사업자등록번호</span>
        <span>서울시 강서구 공항대로 45번길 44 청림오피스텔 604호</span>
        <span>&copy; 2026 ITDO. All rights reserved.</span>
      </div>

      <LinkButton href="/contact" text="상담 가능" variant="light" className="btn-twinkle" floating />
    </footer>
  )
}
export default Footer